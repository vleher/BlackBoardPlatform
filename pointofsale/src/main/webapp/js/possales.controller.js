app.controller('SalesController', SalesController);

function SalesController(dataService) {
    var vm = this;

    vm.sales = {};

    vm.getSales = function() {
        dataService.getData("sale/search", vm.searchquery).then(function(response){
            console.log("Sales Orders ", response.data);
            vm.sales = response.data;
        });
    }

    vm.selectSalesOrder = function (salesOrder) {
        vm.order = salesOrder;
    }

    vm.addItem = function () {
        console.log("Search/Add Item to Order ", vm.searchquery);

        // search inventory to get item
        dataService.postData('inventory/search', vm.searchquery).then(
                function (response) {
                    console.log("search results ", response, response.data)
                    for (var item in response.data) {
                        console.log('Item :', response.data[item]);
                        vm.order.items.push(response.data[item]);
                    }
                    // update order to Backend
                    vm.saveorder();
                }
        );
    }

    vm.removeItem = function (item) {
        console.log("Removing item", item);

        // remove item from order

        // update order
    }

    vm.saveorder = function () {
        dataService.postData('sale/add', vm.order).then(
            function (response) {
                console.log('Saved order...', vm.order, response);
                vm.order = response.data;
            }
        );
    }

    vm.newsale = function () {
        console.log("Starting a new sale ..");
        // create a new order in the backend
        dataService.getData("sale/createnew").then(function (response) {
            console.log("Sales Order", response);
            vm.order = response.data;
        });
    }
}