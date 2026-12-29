#!/usr/bin/env python3
"""Generate buildable packages from preserved, accepted Java submissions."""
import json, re, hashlib
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
MODULES = ['arrays-strings', 'dynamic-programming', 'graphs', 'trees', 'linked-lists', 'data-structures', 'math-search']

def write(path, text):
    path = ROOT / path
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(text, encoding='utf-8', newline='\n')

def clean(code):
    return re.sub(r'/\*.*?\*/|//[^\n]*', '', code, flags=re.S)

def module_for(p, code):
    name = p['title'].lower()
    if 'TreeNode' in code or re.search(r'tree|bst|trie', name): return 'trees'
    if 'ListNode' in code or 'linked list' in name: return 'linked-lists'
    if re.search(r'design|calendar|iterator|dictionary|cache|median from|random|shuffle|map sum|data stream|serialize|deserialize', name): return 'data-structures'
    if re.search(r'graph|course|island|network|ladder|mutation|lock|redundant|accounts merge|itinerary|frog|water|swim|bus routes|connect|dependencies|alien|skyline', name): return 'graphs'
    if re.search(r'subsequence|palindrom|edit distance|delete|earn|coin|knapsack|stock|robber|partition|target sum|combination sum|word break|interleav|decode|scramble|regular expression|wildcard|paths|tiling|balloon|remove boxes|dungeon|freedom trail|strange printer|stone game|playlist|attendance|knight|soup|cherry|predict|can i win|integer break|squares|maximum length of repeated', name): return 'dynamic-programming'
    if re.search(r'number|integer|digit|sum of|fraction|divide|sqrt|power|pow\(|multiply|multiplication|bulb|rectangle|circle|square|geometry|point|reach|grammar|permutation|combination|subsets|queen|sudoku|search|kth|k-th|factor|bitwise|bits|hamming|arrangement|prime|rabbits|water jug|magical|elimination', name): return 'math-search'
    return 'arrays-strings'

TREE = '''public class TreeNode {
    public int val;
    public TreeNode left, right;
    public TreeNode() {}
    public TreeNode(int val) { this.val = val; }
    public TreeNode(int val, TreeNode left, TreeNode right) { this.val=val; this.left=left; this.right=right; }
}
'''
LIST = '''public class ListNode {
    public int val;
    public ListNode next;
    public ListNode() {}
    public ListNode(int val) { this.val=val; }
    public ListNode(int val, ListNode next) { this.val=val; this.next=next; }
}
'''
NESTED = '''public class NestedInteger {
    private Integer value;
    private java.util.List<NestedInteger> list;
    public NestedInteger() { list = new java.util.ArrayList<>(); }
    public NestedInteger(int value) { this.value=value; }
    public boolean isInteger() { return value != null; }
    public Integer getInteger() { return value; }
    public void setInteger(int value) { this.value=value; this.list=null; }
    public void add(NestedInteger child) { if (list==null) { list=new java.util.ArrayList<>(); value=null; } list.add(child); }
    public java.util.List<NestedInteger> getList() { return list; }
}
'''

MOUNTAIN = '''public interface MountainArray {
    int get(int index);
    int length();
}
'''

MASTER = '''public interface Master {
    int guess(String word);
}
'''

def helpers(pid, code):
    result = {}
    for name, body in [('TreeNode', TREE), ('ListNode', LIST), ('NestedInteger', NESTED), ('MountainArray', MOUNTAIN), ('Master', MASTER)]:
        if re.search(r'\b'+name+r'\b',code) and not re.search(r'\b(?:class|interface)\s+'+name+r'\b',code): result[name]=body
    if 'Employee' in code and not re.search(r'class\s+Employee\b',code):
        result['Employee']='public class Employee { public int id; public int importance; public java.util.List<Integer> subordinates; }\n'
    if re.search(r'\bNode\b', code) and not re.search(r'class\s+Node\b', code):
        if pid in (116,117): body='public int val; public Node left,right,next; public Node() {} public Node(int v) {val=v;} public Node(int v,Node l,Node r,Node n) {val=v;left=l;right=r;next=n;}'
        elif pid==133: body='public int val; public java.util.List<Node> neighbors; public Node() {this(0);} public Node(int v) {val=v;neighbors=new java.util.ArrayList<>();} public Node(int v,java.util.ArrayList<Node> n) {val=v;neighbors=n;}'
        elif pid==138: body='public int val; public Node next,random; public Node(int v) {val=v;}'
        elif pid==430: body='public int val; public Node prev,next,child; public Node() {} public Node(int v) {val=v;}'
        elif pid in (427,558): body='public boolean val,isLeaf; public Node topLeft,topRight,bottomLeft,bottomRight; public Node() {} public Node(boolean v,boolean leaf) {val=v;isLeaf=leaf;} public Node(boolean v,boolean leaf,Node tl,Node tr,Node bl,Node br) {val=v;isLeaf=leaf;topLeft=tl;topRight=tr;bottomLeft=bl;bottomRight=br;}'
        elif pid in (429,589,590,559): body='public int val; public java.util.List<Node> children; public Node() {} public Node(int v) {val=v;} public Node(int v,java.util.List<Node> c) {val=v;children=c;}'
        else: raise ValueError('Unknown Node shape: '+str(pid))
        result['Node']='public class Node { '+body+' }\n'
    if 'extends SolBase' in code:
        result['SolBase']='public class SolBase { public int rand7() { return java.util.concurrent.ThreadLocalRandom.current().nextInt(1,8); } }\n'
    return result

def main():
    records={}
    for path in sorted((ROOT/'export').glob('recovered-*.json')):
        for p in json.loads(path.read_text()): records[int(p['title'].split('.')[0])]=p
    manifest=[]
    for pid,p in sorted(records.items()):
        original=p['code']
        code=clean(original)
        match=re.search(r'\b(?:public\s+)?class\s+(\w+)',code)
        if not match: raise ValueError('No class: '+p['title'])
        cls=match.group(1)
        mod=module_for(p,code)
        package=f'io.github.xplore.leetcode.p{pid:04d}'
        folder=f'{mod}/src/main/java/'+package.replace('.','/')
        # Expose the entry class without changing its method signatures or algorithm.
        adapted=re.sub(r'(?m)^(\s*)(?:public\s+)?class\s+'+re.escape(cls)+r'\b',r'\1public class '+cls,original,count=1)
        prefix=f'package {package};\n\nimport java.util.*;\nimport java.math.*;\n\n'
        write(f'{folder}/{cls}.java',prefix+adapted+'\n')
        original_path=f'submissions/p{pid:04d}/{cls}.java'
        write(original_path,original)
        for name,body in helpers(pid,code).items(): write(f'{folder}/{name}.java',f'package {package};\n\n/** Local equivalent of a LeetCode-provided type. */\n'+body)
        manifest.append({'id':pid,'title':p['title'],'module':mod,'class':package+'.'+cls,'source':f'{folder}/{cls}.java','original':original_path,'submission':p['url'],'verdict':p.get('verdict'),'submitted':p.get('submitted'),'sha256':hashlib.sha256(original.encode()).hexdigest()})
    write('manifest.json',json.dumps(manifest,indent=2)+'\n')
    modules='\n'.join(f'    <module>{m}</module>' for m in MODULES)
    write('pom.xml',f'''<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
  <modelVersion>4.0.0</modelVersion>
  <groupId>io.github.xplore</groupId><artifactId>leetcode-java-solutions</artifactId><version>1.0-SNAPSHOT</version>
  <packaging>pom</packaging>
  <properties><maven.compiler.release>17</maven.compiler.release><project.build.sourceEncoding>UTF-8</project.build.sourceEncoding></properties>
  <modules>
{modules}
  </modules>
  <build><pluginManagement><plugins>
    <plugin><groupId>org.apache.maven.plugins</groupId><artifactId>maven-compiler-plugin</artifactId><version>3.13.0</version></plugin>
    <plugin><groupId>org.apache.maven.plugins</groupId><artifactId>maven-surefire-plugin</artifactId><version>3.5.2</version></plugin>
  </plugins></pluginManagement></build>
</project>
''')
    for mod in MODULES:
        write(f'{mod}/pom.xml',f'''<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
  <modelVersion>4.0.0</modelVersion>
  <parent><groupId>io.github.xplore</groupId><artifactId>leetcode-java-solutions</artifactId><version>1.0-SNAPSHOT</version></parent>
  <artifactId>{mod}</artifactId>
</project>
''')
    write('INDEX.md','# Problem index\n\n| # | Problem | Module | Original | Accepted submission |\n|---|---|---|---|---|\n'+''.join(f"| {m['id']} | [{m['title']}]({m['source']}) | {m['module']} | [Java]({m['original']}) | [LeetCode]({m['submission']}) |\n" for m in manifest))
    print(f'Generated {len(manifest)} solutions in {len(MODULES)} modules.')

if __name__=='__main__': main()
