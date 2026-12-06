let string = "Ui Dev Interview";

console.log(string.toLowerCase().replaceAll(" ", "_"));

function replace(str) {
    let spl = str.split(" ");
    console.log(spl);

    for (let i = 0; i < spl.length; i++) {
        spl[i] = spl[i].charAt(0).toLowerCase() + spl[i].slice(1);
    }
    console.log(spl);

    console.log(spl.join("_"));
}

function replace2(str) {
    let spl = str.split(" ");
    console.log(spl);

    for (let i = 0; i < spl.length; i++) {
        if (i === 0) {
            spl[i] = spl[i].toLowerCase();
            continue;
        }
        spl[i] = "_" + spl[i].toLowerCase();
    }
    console.log(spl.join(""));
}

replace(string);
replace2(string);
