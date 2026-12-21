import java.util.*;

/** Dependency-free regression checks for project integration and selected algorithms. */
public class RegressionTests {
    private static int checks;
    private static void check(boolean ok, String message) {
        checks++;
        if (!ok) throw new AssertionError(message);
    }
    public static void main(String[] args) {
        var temperatures = new io.github.xplore.leetcode.p0739.Solution();
        check(Arrays.equals(temperatures.dailyTemperatures(new int[]{73,74,75,71,69,72,76,73}),new int[]{1,1,4,2,1,1,0,0}),"temperatures example");
        check(Arrays.equals(temperatures.dailyTemperatures(new int[]{3,3,2,1}),new int[4]),"non-increasing temperatures");
        Random random = new Random(20261204);
        for(int trial=0;trial<100;trial++) {
            int[] input=new int[1+random.nextInt(50)],expected=new int[input.length];
            for(int inputIndex=0;inputIndex<input.length;inputIndex++) input[inputIndex]=30+random.nextInt(71);
            for(int inputIndex=0;inputIndex<input.length;inputIndex++) for(int innerIndex=inputIndex+1;innerIndex<input.length;innerIndex++) if(input[innerIndex]>input[inputIndex]) {expected[inputIndex]=innerIndex-inputIndex;break;}
            check(Arrays.equals(temperatures.dailyTemperatures(input),expected),"random temperatures "+trial);
        }
        var network=new io.github.xplore.leetcode.p0743.Solution();
        check(network.networkDelayTime(new int[][]{{2,1,1},{2,3,1},{3,4,1}},4,2)==2,"network shortest paths");
        check(network.networkDelayTime(new int[][]{{1,2,1}},2,2)==-1,"unreachable network");
        check(network.networkDelayTime(new int[][]{{1,2,0},{2,3,0}},3,1)==0,"zero-weight edges");
        var lock=new io.github.xplore.leetcode.p0752.Solution();
        check(lock.openLock(new String[]{"0201","0101","0102","1212","2002"},"0202")==6,"lock detour");
        check(lock.openLock(new String[]{"0000"},"8888")==-1,"blocked lock origin");
        check(lock.openLock(new String[0],"0000")==0,"lock already open");
        check(lock.openLock(new String[0],"0009")==1,"lock wraps backwards");
        var calendar=new io.github.xplore.leetcode.p0731.MyCalendarTwo();
        check(calendar.book(10,20),"first booking");
        check(calendar.book(50,60),"disjoint booking");
        check(calendar.book(10,40),"double booking allowed");
        check(!calendar.book(5,15),"triple booking rejected");
        check(calendar.book(5,10),"touching endpoint allowed");
        check(calendar.book(25,55),"calendar preserved after rejection");
        var rearrange=new io.github.xplore.leetcode.p0767.Solution();
        for(String input:new String[]{"aab","aaab","a","vvvlo","aabbcc","zzzzxxxxxy"}) {
            String output=rearrange.reorganizeString(input);
            int[] counts=new int[26];for(char character:input.toCharArray())counts[character-'a']++;
            int max=Arrays.stream(counts).max().orElse(0);
            if(max>(input.length()+1)/2)check(output.isEmpty(),"impossible reorganization");
            else {
                check(output.length()==input.length(),"reorganization length");
                for(int charIndex=0;charIndex<output.length();charIndex++){counts[output.charAt(charIndex)-'a']--;if(charIndex>0)check(output.charAt(charIndex)!=output.charAt(charIndex-1),"adjacent letters differ");}
                check(Arrays.stream(counts).allMatch(item->item==0),"reorganization preserves letters");
            }
        }
        var monotone=new io.github.xplore.leetcode.p0738.Solution();
        check(monotone.monotoneIncreasingDigits(332)==299,"monotone cascading correction");
        check(monotone.monotoneIncreasingDigits(10)==9,"monotone power of ten");
        check(monotone.monotoneIncreasingDigits(1234)==1234,"already monotone");
        var grammar=new io.github.xplore.leetcode.p0779.Solution();
        String row="0";
        for(int size=1;size<=8;size++) {
            for(int charIndex=1;charIndex<=row.length();charIndex++) check(grammar.kthGrammar(size,charIndex)==row.charAt(charIndex-1)-'0',"grammar "+size+":"+charIndex);
            StringBuilder next=new StringBuilder();for(char character:row.toCharArray())next.append(character=='0'?"01":"10");row=next.toString();
        }
        var partitions=new io.github.xplore.leetcode.p0763.Solution();
        check(partitions.partitionLabels("ababcbacadefegdehijhklij").equals(List.of(9,7,8)),"partition labels");
        check(partitions.partitionLabels("aaaa").equals(List.of(4)),"one partition");
        check(partitions.partitionLabels("abc").equals(List.of(1,1,1)),"independent partitions");
        var chain=new io.github.xplore.leetcode.p0725.ListNode(1,
            new io.github.xplore.leetcode.p0725.ListNode(2,new io.github.xplore.leetcode.p0725.ListNode(3)));
        var parts=new io.github.xplore.leetcode.p0725.Solution().splitListToParts(chain,5);
        check(parts.length==5 && parts[0].val==1 && parts[1].val==2 && parts[2].val==3,"list partitions preserve order");
        check(parts[0].next==null && parts[1].next==null && parts[2].next==null && parts[3]==null && parts[4]==null,"list partitions terminate and pad");
        var tree=new io.github.xplore.leetcode.p0669.TreeNode(3,
            new io.github.xplore.leetcode.p0669.TreeNode(0,null,new io.github.xplore.leetcode.p0669.TreeNode(2,new io.github.xplore.leetcode.p0669.TreeNode(1),null)),
            new io.github.xplore.leetcode.p0669.TreeNode(4));
        var trimmed=new io.github.xplore.leetcode.p0669.Solution().trimBST(tree,1,3);
        check(trimmed.val==3 && trimmed.right==null && trimmed.left.val==2 && trimmed.left.left.val==1,"BST adapter and trimming");
        for(int trial=0;trial<50;trial++) {
            int size=1+random.nextInt(20),longest=0,total=0;
            int[] input=new int[size],length=new int[size],count=new int[size];
            for(int index=0;index<size;index++) {
                input[index]=random.nextInt(11)-5; length[index]=count[index]=1;
                for(int innerIndex=0;innerIndex<index;innerIndex++) if(input[innerIndex]<input[index]) {
                    if(length[innerIndex]+1>length[index]) {length[index]=length[innerIndex]+1;count[index]=count[innerIndex];}
                    else if(length[innerIndex]+1==length[index]) count[index]+=count[innerIndex];
                }
                if(length[index]>longest){longest=length[index];total=count[index];}
                else if(length[index]==longest)total+=count[index];
            }
            check(new io.github.xplore.leetcode.p0673.Solution().findNumberOfLIS(input)==total,"random LIS counts "+trial);
        }
        System.out.println("Passed "+checks+" regression checks.");
    }
}
