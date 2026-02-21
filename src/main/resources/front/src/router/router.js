import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import ExamPaper from '../pages/exam/examPaper'
import Exam from '../pages/exam/exam'
import ExamList from '../pages/exam/examList'
import ExamRecord from '../pages/exam/examRecord'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import zixunshiList from '../pages/zixunshi/list'
import zixunshiDetail from '../pages/zixunshi/detail'
import zixunshiAdd from '../pages/zixunshi/add'
import zixunleixingList from '../pages/zixunleixing/list'
import zixunleixingDetail from '../pages/zixunleixing/detail'
import zixunleixingAdd from '../pages/zixunleixing/add'
import yuyuexinxiList from '../pages/yuyuexinxi/list'
import yuyuexinxiDetail from '../pages/yuyuexinxi/detail'
import yuyuexinxiAdd from '../pages/yuyuexinxi/add'
import xinliwenzhangList from '../pages/xinliwenzhang/list'
import xinliwenzhangDetail from '../pages/xinliwenzhang/detail'
import xinliwenzhangAdd from '../pages/xinliwenzhang/add'
import xinqingrijiList from '../pages/xinqingriji/list'
import xinqingrijiDetail from '../pages/xinqingriji/detail'
import xinqingrijiAdd from '../pages/xinqingriji/add'
import scoredeterminationList from '../pages/scoredetermination/list'
import scoredeterminationDetail from '../pages/scoredetermination/detail'
import scoredeterminationAdd from '../pages/scoredetermination/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import chatmessageList from '../pages/chatmessage/list'
import chatmessageDetail from '../pages/chatmessage/detail'
import chatmessageAdd from '../pages/chatmessage/add'
import friendList from '../pages/friend/list'
import friendDetail from '../pages/friend/detail'
import friendAdd from '../pages/friend/add'
import menuList from '../pages/menu/list'
import menuDetail from '../pages/menu/detail'
import menuAdd from '../pages/menu/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'examPaper',
					component: ExamPaper
				},
				{
					path: 'examList',
					component:ExamList
				},
				{
					path: 'examRecord/:type',
					component:ExamRecord
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'zixunshi',
					component: zixunshiList
				},
				{
					path: 'zixunshiDetail',
					component: zixunshiDetail
				},
				{
					path: 'zixunshiAdd',
					component: zixunshiAdd
				},
				{
					path: 'zixunleixing',
					component: zixunleixingList
				},
				{
					path: 'zixunleixingDetail',
					component: zixunleixingDetail
				},
				{
					path: 'zixunleixingAdd',
					component: zixunleixingAdd
				},
				{
					path: 'yuyuexinxi',
					component: yuyuexinxiList
				},
				{
					path: 'yuyuexinxiDetail',
					component: yuyuexinxiDetail
				},
				{
					path: 'yuyuexinxiAdd',
					component: yuyuexinxiAdd
				},
				{
					path: 'xinliwenzhang',
					component: xinliwenzhangList
				},
				{
					path: 'xinliwenzhangDetail',
					component: xinliwenzhangDetail
				},
				{
					path: 'xinliwenzhangAdd',
					component: xinliwenzhangAdd
				},
				{
					path: 'xinqingriji',
					component: xinqingrijiList
				},
				{
					path: 'xinqingrijiDetail',
					component: xinqingrijiDetail
				},
				{
					path: 'xinqingrijiAdd',
					component: xinqingrijiAdd
				},
				{
					path: 'scoredetermination',
					component: scoredeterminationList
				},
				{
					path: 'scoredeterminationDetail',
					component: scoredeterminationDetail
				},
				{
					path: 'scoredeterminationAdd',
					component: scoredeterminationAdd
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'chatmessage',
					component: chatmessageList
				},
				{
					path: 'chatmessageDetail',
					component: chatmessageDetail
				},
				{
					path: 'chatmessageAdd',
					component: chatmessageAdd
				},
				{
					path: 'friend',
					component: friendList
				},
				{
					path: 'friendDetail',
					component: friendDetail
				},
				{
					path: 'friendAdd',
					component: friendAdd
				},
				{
					path: 'menu',
					component: menuList
				},
				{
					path: 'menuDetail',
					component: menuDetail
				},
				{
					path: 'menuAdd',
					component: menuAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
		{
			path: '/exam',
			component: Exam
		}
	]
})
