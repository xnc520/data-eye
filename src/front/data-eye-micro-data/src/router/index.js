import {createRouter, createWebHashHistory, createWebHistory} from 'vue-router'
import Home from '../views/Home.vue'

const routes = [
    {
        path: '/microData',
        name: 'microData',
        component: Home
    },
    {
        path: '/',
        name: 'About',
        // route level code-splitting
        // this generates a separate chunk (about.[hash].js) for this route
        // which is lazy-loaded when the route is visited.
        component: () => import(/* webpackChunkName: "about" */ '../views/About.vue')
    },
    {
        path: '/dataSourceIndex',
        name: 'DataSourceIndex',
        component: () => import( '../views/data-source/DataSourceIndex.vue')
    },
    {
        path: '/dataSourceList',
        name: 'DataSourceList',
        component: () => import( '../views/data-source/DataSourceList.vue')
    }
]

const router = createRouter({
    history: createWebHashHistory(process.env.BASE_URL),
    model: history,
    routes
})

export default router
