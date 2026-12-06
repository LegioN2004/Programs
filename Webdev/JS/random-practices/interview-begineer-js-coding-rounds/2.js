let input = "ui_dev_guide";

function replace(str) {
    const fragment = str.split("_");
    console.log(fragment);

    for (let i = 0; i < fragment.length; i++) {
        fragment[i] =
            fragment[i].charAt(0).toUpperCase() + fragment[i].slice(1);
    }

    console.log(fragment);
    console.log(fragment.join(" "));
}

replace(input);

// for (let i = 0; i < input.length; i++) {
//     const element = input[i];
// }
