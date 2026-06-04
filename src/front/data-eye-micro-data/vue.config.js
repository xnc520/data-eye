const CompressionPlugin = require("compression-webpack-plugin");
const UglifyJsPlugin = require("uglifyjs-webpack-plugin");
const Version = new Date().getTime();
module.exports = {
    transpileDependencies: ['proxy-polyfill' , 'vue-grid-layout'],
    publicPath: './',
    devServer: {
        port: 8083,//端口
        open: true,//项目启动后是否在浏览器自动打开
        proxy: {
            "/api": {
                target: "http://localhost:8082",//接口域名
                changeOrigin: false, //是否跨域
                ws: false,//是否代理 websockets
                pathRewrite: {
                    "^/api": "",
                },
            },
        }
    },
    configureWebpack: (config) => {
        //  引入uglifyjs-webpack-plugin
        let UglifyPlugin = require('uglifyjs-webpack-plugin');
        if (process.env.NODE_ENV == 'production') {
            // 为生产环境修改配置
            config.mode = 'production'
            // 将每个依赖包打包成单独的js文件
            let optimization = {
                minimizer: [new UglifyPlugin({
                    uglifyOptions: {
                        warnings: false,
                        compress: {
                            drop_console: true,
                            drop_debugger: false,
                            pure_funcs: ['console.log']
                        }
                    }
                })]
            }
            Object.assign(config, {
                optimization
            })
        } else {
            // 为开发环境修改配置
            config.mode = 'development'
        }
    }
}
