module.exports = function (config) {
    config.set({
        basePath: '',
        frameworks: ['jasmine'],

        files: [
            'https://ajax.googleapis.com/ajax/libs/angularjs/1.8.2/angular.min.js',
            'https://ajax.googleapis.com/ajax/libs/angularjs/1.8.2/angular-mocks.js',
            'app.js',
            'tests/**/*.spec.js'
        ],

        preprocessors: {
            'app.js': ['coverage']
        },

        reporters: ['progress', 'coverage'],

        coverageReporter: {
            type: 'html',
            dir: 'coverage/'
        },

        browsers: ['ChromeHeadless'],

        singleRun: true
    });
};