const arr = [5, 5, 5, 2, 2, 2, 2, 2, 9, 4]; //
const res = {}; //

//loop //
//res[index] ? present++: =1; //
for (const i of arr) {
    //
    res[i] = res[i] ? res[i] + 1 : 1; //
}

console.log(res); //
