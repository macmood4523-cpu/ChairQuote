const assert=require('node:assert/strict'),fs=require('fs');
const elements={},document={getElementById(id){return elements[id]??={insertAdjacentHTML(){},validity:{valid:true},click(){this.onclick()}}},querySelectorAll(){return []}},localStorage={getItem(){},setItem(k,v){this[k]=v}};
eval(fs.readFileSync(__dirname+'/app/src/main/assets/index.html','utf8').split('<script>')[1].split('</script>')[0]+`
$('style').value='Braids'; calc();
assert.equal(q.t,23500);assert.equal($('down').textContent,'$47.00');assert.equal($('net').textContent,'$37.00');
$('hours').value=2.5;calc();assert.equal($('due').textContent,'$108.00');assert.ok(q.msg.includes('$135.00'));assert.ok(!q.msg.includes('cost'));
$('save').click();assert.equal(JSON.parse(localStorage.quotes1)[0].t,13500);
load(5,[1,20,5,0,30,0],'Twists');assert.equal($('net').textContent,'−$10.00');assert.equal($('due').textContent,'$25.00');
$('custom').value='';calc();assert.equal($('save').disabled,true);
$('brand').value='Bella Studio';load(5,[2.5,50,25,5,10,20],'Braids');
assert.equal(q.t,15500);assert.equal($('down').textContent,'$31.00');
assert.equal($('net').textContent,'$48.00');
assert.ok(q.msg.startsWith('Bella Studio'));assert.ok(!q.msg.includes('48.00'));
assert.ok(setMenu([{name:q.name,vals:q.vals}]));
assert.equal(JSON.parse(localStorage.services2)[0].name,'Braids');
load(5,[1.15,0.10,1,0,0,100],'Rounding');
assert.equal(q.t,112);assert.equal($('due').textContent,'$0.00');
console.log('PASS');
`);
