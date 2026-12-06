const piyush = {
    name: "Piyush Garg",
    sayName: function () {
        console.log(this.name);
    },
};

const jhon = {
    name: "Jhon Doe",
    sayName: function () {
        console.log(this.name);
    },
};

jhon.sayName.call(piyush);
