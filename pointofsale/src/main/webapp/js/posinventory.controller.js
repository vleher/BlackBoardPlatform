app.controller('InventoryController', InventoryController);

function InventoryController(dataService) {
    var vm = this;

    vm.product = {};

    vm.addProduct = function () {
        dataService.postData('inventory/add', vm.product).then(function () {
            console.log("Product Added...")
        });
    }

    vm.getAllProducts = function () {
        dataService.getData('inventory/search').then(function (response) {
            vm.allProducts = response.data;
            console.log("Get all Products :", response);
        });
    }

    vm.selectProduct = function (selProd) {
        console.log("Selected Product", selProd)
        vm.product = selProd;
    }
}