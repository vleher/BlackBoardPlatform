/*
 */
var app = angular.module('dydabosample', ['ngSanitize']);

app.controller('HomePageController', function (dataService) {
    var vm = this;
    // Empty product data
    vm.product = {
        "sellers": [{}]
    };

    vm.saveProduct = function () {
        console.log("Adding Product....", vm.product);
        postUrl = '/dydaboservlet/add/';
        dataService.submitData(postUrl, vm.product).then(function () {
            vm.getAllProducts();
        });
    }

    vm.updateProduct = function () {
        console.log("Updating Product....", vm.product);
        postUrl = '/dydaboservlet/update/';
        dataService.submitData(postUrl, vm.product).then(function () {
            vm.getAllProducts();
        });
    }

    vm.prodList = {};

    vm.getAllProducts = function () {
        getUrl = '/dydaboservlet/get/all';
        dataService.getData(getUrl).then(function (dataResponse) {
            console.log("Got prod list", dataResponse);
            vm.prodList = dataResponse.data;
            vm.product = {
                "sellers": [{}]
            };
        });
    }

    vm.searchTitle = function () {
        getUrl = '/dydaboservlet/search/productName';
        console.log("Search Title:" + vm.searchtitle.text);
        if (vm.searchtitle.text) {
            getUrl += '/' + vm.searchtitle.text;
            dataService.getData(getUrl).then(function (dataResponse) {
                console.log("Got prod list", dataResponse);
                vm.prodList = dataResponse.data;
            });
        } else {
            vm.getAllProducts();
        }
    }

    vm.searchPrice = function () {
        getUrl = '/dydaboservlet/search/price';

        if (vm.startprice && vm.startprice.text) {
            console.log("Start Price:", vm.startprice.text);
            getUrl += '/' + vm.startprice.text;
            if (vm.endprice && vm.endprice.text) {
                console.log("End Price:", vm.startprice.text, vm.endprice.text);
                getUrl += '/' + vm.endprice.text;
            }
            dataService.getData(getUrl).then(function (dataResponse) {
                console.log("Got prod list", dataResponse);
                vm.prodList = dataResponse.data;
            });
        } else if (vm.endprice && vm.endprice.text) {
            console.log("Start Price:", vm.startprice);
            if (vm.startprice && vm.startprice.text) {
                getUrl += '/' + vm.startprice.text;
            } else {
                getUrl += '/0' + vm.startprice.text;
            }
            if (vm.endprice && vm.endprice.text) {
                console.log("End Price:", vm.startprice.text, vm.endprice.text);
                getUrl += '/' + vm.endprice.text;
            }
            dataService.getData(getUrl).then(function (dataResponse) {
                console.log("Got prod list", dataResponse);
                vm.prodList = dataResponse.data;
            });
        } else {
            vm.getAllProducts();
        }
    }

    vm.prodSelect = function (selectProd) {
        vm.product = selectProd;
    }

    // on page load
    vm.getAllProducts();
});

// A Data service to get and post json to the server
app.service('dataService', function ($http) {
    this.getData = function (url) {
        console.log('Getting URL ', url);
        return $http.get(url);
    };

    this.submitData = function (postUrl, model) {
        console.log("Submitting Data", postUrl, model);
        return $http({
            method: 'POST',
            url: postUrl,
            data: model
        });
    }
});

