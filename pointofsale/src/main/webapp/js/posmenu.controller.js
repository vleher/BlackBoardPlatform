app.controller('MenuController', MenuController);

function MenuController($location) {
    var vm = this;

    vm.home = function () {
        $location.path("/");
    }

    vm.newsale = function () {
        $location.path("/sales");
    }

    vm.inventory = function () {
        $location.path("/inventory");
    }

    vm.sales = function () {
        $location.path("/sales")
    }

}

