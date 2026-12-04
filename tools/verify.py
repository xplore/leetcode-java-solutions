#!/usr/bin/env python3
"""Verify source integrity, compile every module, and run regression checks."""
import hashlib,json,shutil,subprocess
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
manifest=json.loads((ROOT/'manifest.json').read_text())
inventory=json.loads((ROOT/'export/inventory.json').read_text())
expected={int(p['title'].split('.')[0]):p for p in inventory}
actual={p['id']:p for p in manifest}
assert len(actual)==len(manifest), 'Duplicate problem IDs in manifest'
assert set(actual)==set(expected), f'Inventory mismatch: missing={sorted(set(expected)-set(actual))}, extra={sorted(set(actual)-set(expected))}'
for item in manifest:
    assert item['submission'].startswith(expected[item['id']]['problemUrl']+'submissions/'), item['submission']
    source=(ROOT/item['original']).read_bytes()
    assert hashlib.sha256(source).hexdigest()==item['sha256'],item['original']
sources=sorted(str(p.relative_to(ROOT)) for p in ROOT.glob('*/src/main/java/**/*.java'))
sources.append('tools/RegressionTests.java')
target=ROOT/'target/verification'
target.mkdir(parents=True,exist_ok=True)
args=ROOT/'target/java-sources.txt'
args.write_text('\n'.join(sources)+'\n')
if shutil.which('javac'):
    compiler=['javac','--release','17']
else:
    # Some runtimes contain jdk.compiler but omit the javac launcher and ct.sym.
    compiler=['java','-m','jdk.compiler/com.sun.tools.javac.Main','-source','17','-target','17']
subprocess.run(compiler+['-encoding','UTF-8','-d',str(target),'@'+str(args)],cwd=ROOT,check=True)
subprocess.run(['java','-cp',str(target),'RegressionTests'],cwd=ROOT,check=True)
print(f'Checked {len(manifest)} original source hashes and compiled {len(sources)} Java files.')
