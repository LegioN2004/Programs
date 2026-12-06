var fullName = "first name";

var obj = {
    fullName: "Hacked name",

    prop: {
        fullName: "inside prop",
        getFullName: function () {
            return this.fullName;
        },
    },

    getFullName: function () {
        return this.fullName;
    },

    getFullNameV2: () => this.fullName,

    getFullNameV3: (function () {
        // return this.fullName; // also undefined becuase IIFE doesn't have this
        return "hello hi iffe"; // also undefined becuase IIFE doesn't have this
    })(), // iife
};

console.log(obj.prop.getFullName()); // inside prop
console.log(obj.getFullName()); // hacked name
console.log(obj.getFullNameV2());
// console.log(obj.getFullNameV3()); // wrong, this is a property so it mustn't be called
console.log(obj.getFullNameV3);
