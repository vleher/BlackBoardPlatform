
var app = angular.module('PointOfSale', ['ngSanitize', 'ngRoute']);

app.config(function ($routeProvider) {
    $routeProvider
            .when("/", {
                templateUrl: "templates/dashboard.html"
            })
            .when("/newsale", {
                templateUrl: "templates/newsale.html"
            })
            .when("/inventory", {
                templateUrl: "templates/inventory.html"
            })
            .when("/sales", {
                templateUrl: "templates/sales.html"
            })
});

app.service('dataService',
        function ($http) {
            var cxtpath = '/';
            // A Data service to get and post json to the server
            this.getData = function (url) {
                console.log('Getting URL ', url);
                return $http.get(cxtpath + url);
            };
            this.postData = function (postUrl, model) {
                console.log("Submitting Data", model);
                return $http({
                    method: 'POST',
                    url: cxtpath + postUrl,
                    data: model
                });
            }
        }
);