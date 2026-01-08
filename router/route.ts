import { RouteRecordRaw } from 'vue-router';


declare module 'vue-router' {
	interface RouteMeta {
		title?: string;
		isLink?: string;
		isHide?: boolean;
		isKeepAlive?: boolean;
		isAffix?: boolean;
		isIframe?: boolean;
		roles?: string[];
		icon?: string;
	}
}


export const dynamicRoutes: Array<RouteRecordRaw> = [
	{
		path: '/',
		name: '/',
		component: () => import('/@/layout/index.vue'),
		redirect: '/home',
		meta: {
			isKeepAlive: true,
		},
		    children: [
          {
         path: '/record',
        name: 'record',
         component: () => import('/@/views/record/index.vue'),
         meta: { title: '体测记录', icon: 'el-icon-data-line' }
          },
      {
        path: '/home',
        name: 'home',
        component: () => import('/@/views/home/index.vue'),
        meta: {
          title: '首页',
          isLink: '',
          isHide: false,
          isKeepAlive: true,
          isAffix: false,
          isIframe: false,
          roles: ['admin', 'common', 'specialist'],
          icon: 'iconfont icon-shouye',
        },
      },
      {
        path: '/usermanage',
        name: 'usermanage',
        component: () => import('/@/views/userManage/index.vue'),
        meta: {
          title: '用户管理',
          isLink: '',
          isHide: false,
          isKeepAlive: true,
          isAffix: false,
          isIframe: false,
          roles: ['admin'], // 只有管理员能看见
          icon: 'iconfont icon-yonghuguanli', // 或者 el-icon-user
        },
      },
      {
        path: '/menu',
        name: 'menuManage',
        component: () => import('/@/views/menuManage/index.vue'),
        meta: {
          title: '菜单管理',
          isLink: '',
          isHide: false,
          isKeepAlive: true,
          isAffix: false,
          isIframe: false,
          roles: ['admin'],
          icon: 'el-icon-menu',
        },
      },
      {
        path: '/personal',
        name: 'personal',
        component: () => import('/@/views/personal/index.vue'),
        meta: {
          title: '个人中心',
          isLink: '',
          isHide: false,
          isKeepAlive: true,
          isAffix: false,
          isIframe: false,
          roles: ['admin', 'common', 'specialist'], // 所有人都能看见
          icon: 'iconfont icon-gerenzhongxin', // 或者 el-icon-user-solid
        },
      }
    ]
	},
];


export const notFoundAndNoPower = [
	{
		path: '/:path(.*)*',
		name: 'notFound',
		component: () => import('/@/views/error/404.vue'),
		meta: {
			title: 'message.staticRoutes.notFound',
			isHide: true,
		},
	},
	{
		path: '/401',
		name: 'noPower',
		component: () => import('/@/views/error/401.vue'),
		meta: {
			title: 'message.staticRoutes.noPower',
			isHide: true,
		},
	},
];


export const staticRoutes: Array<RouteRecordRaw> = [
	{
		path: '/login',
		name: 'login',
		component: () => import('/@/views/login/index.vue'),
		meta: {
			title: '登录',
		},
	},
	{
		path: '/register',
		name: 'register',
		component: () => import('/@/views/login/register.vue'),
		meta: {
			title: '注册',
		},
	},

];
