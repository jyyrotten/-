import {createRouter,createWebHistory} from 'vue-router'
import HomeView from '../views/Home.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/login',
      name: 'login',
      component: ()=>import('../views/login.vue')//异步加载方式
    },
    {
      path: '/register',
      name: 'register',
      component: ()=>import('../views/Register.vue')//异步加载方式
    },
    {
      path: '/',
      name: 'index',
      redirect: '/login',//没有指定哪个页面时，默认跳转到login页面
    },

      //增加页面操作：添加views目录下的.vue文件，再来配置路由即可
    {
      path: '/about',
      name: 'about',
      component: () => import('../views/About.vue')//延迟加载，访问才加载
    },

    {
      path:'/notfound',
      name:'notfound',
      component:()=>import('../views/404.vue')
    },
//非配置的页面重定向到预设的404页面
    {
      path:'/index',
      name:'index00',
      component:()=>import('../views/home/Index.vue')
    },
    {
      path:'/products',
      name:'products_index',
      component:()=>import('../views/home/ProductList.vue')
    },

    {
      path:'/carts',
      name:'carts',
      component:()=>import('../views/home/Carts.vue')
    },

    {
      path:'/orders',
      name:'orders',
      component:()=>import('../views/home/Orders.vue')
    },

    {
      path:'/details/:id',
      name:'details',
      component:()=>import('../views/home/ProductDetails.vue')
    },

    {
      path:'/search',
      name:'search',
      component:()=>import('../views/home/Search.vue')
    },
    {
      path:'/:pathMatch(.*)',
      redirect:'/notfound'
    },
    {
      path:'/manager',
      name:'manager',
      component:()=>import('../views/Manager.vue'),
      children:[
        {
          path: 'home',
          name: 'home',
          component: HomeView
        },
        {
          path:'user',
          name:'user',
          component:()=>import('../views/User.vue')
        },
        {
          path:'products',
          name:'products',
          component:()=>import('../views/Products.vue')
        },
        {
          path:'orderManager',
          name:'orderManager',
          component:()=>import('../views/OrderManager.vue')
        }

      ]
    },
  ],
})


export default router