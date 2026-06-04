import {createApp} from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import * as ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import VueGridLayout from 'vue-grid-layout';
import VueAxios from 'vue-axios'
import * as Icon from '@element-plus/icons-vue'
import axios from 'axios'
// dev
axios.defaults.baseURL = "/api/xnc";
// prod
//axios.defaults.baseURL = "/xnc";
createApp(App)
    .use(store)
    .use(router)
    .use(VueGridLayout)
    .use(ElementPlus)
    .use(Icon)
    .mount('#app')
App.prototype.axios=axios