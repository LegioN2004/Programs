let arr = [1, 2, 2, 3, 5];

let count = 10;

let Output = [];

let arrSet = new Set(arr);

arrSet.forEach((element) => {
    console.log(element);
});
console.log("------");

for (let i = 1; i <= count; i++) {
    // !arr.includes(i) ? Output.push(i) : "";
    if (!arrSet.has(i)) Output.push(i);
}

for (let i = 0; i < Output.length; i++) {
    console.log(Output[i]);
}
