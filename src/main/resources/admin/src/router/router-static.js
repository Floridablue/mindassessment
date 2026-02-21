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
	import adminexam from '@/views/modules/exampaperlist/exam'
	import exampaperlist from '@/views/modules/exampaperlist/list'
	import yonghu from '@/views/modules/yonghu/list'
	import zixunshi from '@/views/modules/zixunshi/list'
	import zixunleixing from '@/views/modules/zixunleixing/list'
	import yuyuexinxi from '@/views/modules/yuyuexinxi/list'
	import xinliwenzhang from '@/views/modules/xinliwenzhang/list'
	import xinqingriji from '@/views/modules/xinqingriji/list'
	import scoredetermination from '@/views/modules/scoredetermination/list'
	import news from '@/views/modules/news/list'
	import forum from '@/views/modules/forum/list'
	import exampaper from '@/views/modules/exampaper/list'
	import examquestion from '@/views/modules/examquestion/list'
	import examquestionbank from '@/views/modules/examquestionbank/list'
	import examrecord from '@/views/modules/examrecord/list'
	import chatmessage from '@/views/modules/chatmessage/list'
	import friend from '@/views/modules/friend/list'
	import syslog from '@/views/modules/syslog/list'
	import users from '@/views/modules/users/list'
	import menu from '@/views/modules/menu/list'
	import examfailrecord from '@/views/modules/examfailrecord/list'
import config from '@/views/modules/config/list'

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
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/zixunshi',
		name: '咨询师',
		component: zixunshi
	}
	,{
		path: '/zixunleixing',
		name: '咨询类型',
		component: zixunleixing
	}
	,{
		path: '/yuyuexinxi',
		name: '预约信息',
		component: yuyuexinxi
	}
	,{
		path: '/yuyuexinxistat',
		name: '预约信息统计',
		component: yuyuexinxi
	}
	,{
		path: '/xinliwenzhang',
		name: '心理文章',
		component: xinliwenzhang
	}
	,{
		path: '/xinliwenzhangstat',
		name: '心理文章统计',
		component: xinliwenzhang
	}
	,{
		path: '/xinqingriji',
		name: '心情日记',
		component: xinqingriji
	}
	,{
		path: '/xinqingrijistat',
		name: '心情日记统计',
		component: xinqingriji
	}
	,{
		path: '/scoredetermination',
		name: '测评判定',
		component: scoredetermination
	}
	,{
		path: '/news',
		name: '系统公告',
		component: news
	}
	,{
		path: '/forum',
		name: '社区论坛',
		component: forum
	}
	,{
		path: '/exampaper',
		name: '测评卷',
		component: exampaper
	}
	,{
		path: '/examquestion',
		name: '测评试题',
		component: examquestion
	}
	,{
		path: '/examquestionbank',
		name: '测评试题库',
		component: examquestionbank
	}
	,{
		path: '/examrecord',
		name: '测评记录',
		component: examrecord
	}
	,{
		path: '/chatmessage',
		name: '消息表',
		component: chatmessage
	}
	,{
		path: '/friend',
		name: '好友表',
		component: friend
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/menu',
		name: '菜单',
		component: menu
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	,{
		path: '/examfailrecord',
		name: '错题本',
		component: examfailrecord
	}
	,{
		path: '/exampaperlist',
		name: '试卷列表',
		component: exampaperlist
	}
	]
	},
	{
		path: '/adminexam',
		name: 'adminexam',
		component: adminexam,
		meta: {icon:'', title:'adminexam'}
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
