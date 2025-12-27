import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import news from '@/views/modules/news/list'
	import zaixiandiancan from '@/views/modules/zaixiandiancan/list'
	import discussbihebang from '@/views/modules/discussbihebang/list'
	import discussyinpinfenxiang from '@/views/modules/discussyinpinfenxiang/list'
	import bihebang from '@/views/modules/bihebang/list'
	import storeup from '@/views/modules/storeup/list'
	import discusszaixiandiancan from '@/views/modules/discusszaixiandiancan/list'
	import yonghu from '@/views/modules/yonghu/list'
	import shangpinfenlei from '@/views/modules/shangpinfenlei/list'
	import discussrenqibangdan from '@/views/modules/discussrenqibangdan/list'
	import renqibangdan from '@/views/modules/renqibangdan/list'
	import orders from '@/views/modules/orders/list'
	import yinpinfenxiang from '@/views/modules/yinpinfenxiang/list'
	import config from '@/views/modules/config/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/news',
		name: '公告信息',
		component: news
	}
	,{
		path: '/zaixiandiancan',
		name: '在线点餐',
		component: zaixiandiancan
	}
	,{
		path: '/discussbihebang',
		name: '必喝榜评论',
		component: discussbihebang
	}
	,{
		path: '/discussyinpinfenxiang',
		name: '饮品分享评论',
		component: discussyinpinfenxiang
	}
	,{
		path: '/bihebang',
		name: '必喝榜',
		component: bihebang
	}
	,{
		path: '/storeup',
		name: '我的收藏',
		component: storeup
	}
	,{
		path: '/discusszaixiandiancan',
		name: '在线点餐评论',
		component: discusszaixiandiancan
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/shangpinfenlei',
		name: '商品分类',
		component: shangpinfenlei
	}
	,{
		path: '/discussrenqibangdan',
		name: '人气TOP榜',
		component: discussrenqibangdan
	}
	,{
		path: '/renqibangdan',
		name: '人气TOP榜',
		component: renqibangdan
	}
	,{
		path: '/orders/:status',
		name: '订单管理',
		component: orders
	}
	,{
		path: '/yinpinfenxiang',
		name: '饮品分享',
		component: yinpinfenxiang
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/newstype',
		name: '公告信息分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
