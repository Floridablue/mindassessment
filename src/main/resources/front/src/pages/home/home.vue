<template>
	<div class="home-preview">




		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">系统公告</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<!-- 样式九 -->
			<div v-if="newsList.length" class="list list9 index-pv1">
				<div v-for="(item,index) in newsList" v-if="index<6" :key="index" @click="toDetail('newsDetail', item)" class="list-item animation-box">
					<div class="name line1">{{ item.title }}</div>
					<div class="desc line2">{{ item.introduction }}</div>
					<div class="time_item">
						<span class="icon iconfont icon-shijian21"></span>
						<span class="label">发布时间：</span>
						<span class="text">{{item.addtime.split(' ')[0]}}</span>
					</div>
					<div class="publisher_item">
						<span class="icon iconfont icon-geren16"></span>
						<span class="label">发布人：</span>
						<span class="text">{{item.name}}</span>
					</div>
					<div class="new9-list-item-identification">查看详情 →</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
		</div>
		<!-- 新闻资讯 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendxinliwenzhang" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">心理文章推荐</span>
				<span class="recommend_subhead">{{'xinliwenzhang'.toUpperCase()}} RECOMMEND</span>
			</div>
			<!-- 样式三 -->
			<div class="list list3 index-pv1">
				<div class="swiper-container" id="recommendxinliwenzhang">
					<div class="swiper-wrapper">
						<div class="swiper-slide animation-box" v-for="(item,index) in xinliwenzhangRecommend" :key="index" @click="toDetail('xinliwenzhangDetail', item)">
							<img :name="item.id" v-if="preHttp(item.fengmian)" :src="item.fengmian.split(',')[0]" alt="" />
							<img :name="item.id" v-else :src="baseUrl + (item.fengmian?item.fengmian.split(',')[0]:'')" alt="" />
							<div class="name line1">{{item.wenzhangbiaoti}}</div>
							<div class="name line1">{{item.wenzhangfenlei}}</div>
							<div class="time_item">
								<span class="icon iconfont icon-shijian21"></span>
								<span class="label">发布时间：</span>
								<span class="text">{{item.addtime.split(' ')[0]}}</span>
							</div>
							<div class="publisher_item">
								<span class="icon iconfont icon-geren16"></span>
								<span class="label">发布人：</span>
								<span class="text">{{item.zixunshizhanghao}}</span>
							</div>
							<div class="like_item">
								<span class="icon iconfont icon-zan10"></span>
								<span class="label">点赞数：</span>
								<span class="text">{{item.thumbsupnum}}</span>
							</div>
							<div class="collect_item">
								<span class="icon iconfont icon-shoucang10"></span>
								<span class="label">收藏量：</span>
								<span class="text">{{item.storeupnum}}</span>
							</div>
							<div class="view_item">
								<span class="icon iconfont icon-chakan2"></span>
								<span class="label">点击量：</span>
								<span class="text">{{item.clicknum}}</span>
							</div>
						</div>
					</div>
					<!-- 如果需要导航按钮 -->
					<div class="swiper-button-prev"></div>
					<div class="swiper-button-next"></div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('xinliwenzhang')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 商品推荐 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],
				xinliwenzhangRecommend: [],





			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getNewsList();
			this.getList();
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},

			listIndexClick12(index, name) {
				this['listIndex12' + name] = index
				this.getList()
				
				document.querySelectorAll('.lists .list12' + name + ' .list .item').forEach(el => {
				  el.classList.remove("active")
				})
				setTimeout(() => {
				  document.querySelectorAll('.lists .list12' + name + ' .list .item').forEach(el => {
					el.classList.add("active")
				  })
				}, 1);
			},

			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendxinliwenzhang',css:'animate__'},
					{id:'animate_newsnews',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getNewsList() {
				let data = {
					page: 1,
					limit: 6,
					sort: 'addtime',
					order: 'desc'
				}
				this.$http.get('news/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.newsList = res.data.data.list;
					
					}
				});
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
				autoSortUrl = "xinliwenzhang/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "xinliwenzhang/autoSort2";
				}
				data = {
					page: 1,
					limit: 8,
				}
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.xinliwenzhangRecommend = res.data.data.list;
						let options = {"observer":true,"navigation":{"nextEl":".swiper-button-next","prevEl":".swiper-button-prev"},"observeParents":true,"loop":false,"slidesPerView":"4","speed":500,"spaceBetween":30,"autoplay":{"delay":3000,"disableOnInteraction":false}}
						options.pagination = {el:'null'}
						if(options.slidesPerView) {
							options.slidesPerView = Number(options.slidesPerView);
						}
						if(options.spaceBetween) {
							options.spaceBetween = Number(options.spaceBetween);
						}
						this.$nextTick(() => {
							new Swiper('#recommendxinliwenzhang', options)
						})
					}
				});
			
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id, storeupType: 1}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		margin: 0 auto;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.news {
			padding: 80px 7% 80px;
			margin: 0 auto;
			background: url(http://codegen.caihongy.cn/20250728/721948c9cf3b4967bec8abe23fd8d085.png) no-repeat right bottom,url(http://codegen.caihongy.cn/20250728/e903c2d714844b3c9c8a01778f950543.png) no-repeat left top,#f8f8f8;
			width: 100%;
			position: relative;
			order: 8;
			.news_title_box {
				margin: 0px auto;
				background: none;
				width: 100%;
				line-height: 54px;
				.news_title {
					padding: 0;
					color: #e61f4d;
					background: none;
					font-weight: 600;
					display: block;
					width: 100%;
					font-size: 36px;
					line-height: 1.5;
				}
				.news_subhead {
					margin: 0 0 10px;
					color: #ddd;
					background: none;
					display: block;
					width: 100%;
					font-size: 30px;
					line-height: 1;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list9 {
				padding: 0;
				margin: 40px 0 0 -10px;
				background: none;
				display: flex;
				width: calc(100% + 20px);
				flex-wrap: wrap;
				height: auto;
				.list-item {
					cursor: pointer;
					border-radius: 0px;
					padding: 20px 20px 10px 90px;
					margin: 0 15px 30px;
					align-content: center;
					background: url(http://codegen.caihongy.cn/20250728/7838d4a10bbe4aa281e3fbd1cfa4004b.png) no-repeat 20px 20px,#fff;
					display: flex;
					width: calc(50% - 30px);
					align-items: center;
					position: relative;
					flex-wrap: wrap;
					height: auto;
					.name {
						overflow: hidden;
						color: #333;
						white-space: nowrap;
						font-weight: 600;
						width: 100%;
						font-size: 18px;
						line-height: 28px;
						text-overflow: ellipsis;
					}
					.desc {
						max-height: 52px;
						margin: 10px 0 30px;
						overflow: hidden;
						color: #666;
						word-break: break-all;
						display: -webkit-box;
						width: 100%;
						font-size: 16px;
						line-height: 26px;
						text-overflow: ellipsis;
						-webkit-box-orient: vertical;
						-webkit-line-clamp: 2;
					}
					.time_item {
						padding: 0;
						margin: 0 15px 0 0;
						.icon {
							margin: 0 2px 0 0;
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.publisher_item {
						padding: 0;
						margin: 0 15px 0 0;
						.icon {
							margin: 0 2px 0 0;
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.like_item {
						padding: 0;
						margin: 0 15px 0 0;
						.icon {
							margin: 0 2px 0 0;
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.collect_item {
						padding: 0;
						margin: 0 15px 0 0;
						.icon {
							margin: 0 2px 0 0;
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.view_item {
						padding: 0;
						.icon {
							margin: 0 2px 0 0;
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: #666;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.new9-list-item-identification {
						border-radius: 20px;
						padding: 0;
						margin: 10px 0 0 auto;
						color: #666;
						background: none;
						display: block;
						width: 100%;
						font-size: 15px;
						line-height: 36px;
						text-align: right;
					}
				}
			}
			.moreBtn {
				border: 1px solid #ddd;
				cursor: pointer;
				margin: 60px auto 0;
				display: flex;
				line-height: 48px;
				right: 7%;
				border-radius: 0px;
				top: 50px;
				background: #fff;
				width: 160px;
				justify-content: center;
				position: absolute;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #999;
					font-size: 16px;
					order: 2;
				}
				.icon {
					color: #999;
					background: none;
					display: inline-block;
					width: 23px;
					font-size: 16px;
					height: 7px;
				}
			}
		}
		.recommend {
			padding: 60px 7% 60px;
			margin: 0 auto 0;
			background: url(http://codegen.caihongy.cn/20250725/6473992f81384ff0a14cf75351a98e58.png) fixed no-repeat center top / cover,#fff;
			width: 100%;
			position: relative;
			order: 1;
			.recommend_title_box {
				margin: 0 0 10px 5px;
				background: none;
				width: 100%;
				line-height: 54px;
				.recommend_title {
					padding: 0;
					color: #333;
					background: none;
					font-weight: 600;
					display: block;
					width: 100%;
					font-size: 36px;
					line-height: 1.5;
					text-align: left;
				}
				.recommend_subhead {
					margin: 0;
					color: #eee;
					width: 100%;
					font-size: 30px;
					line-height: 36px;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -4px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list3 {
				.swiper-container {
					padding: 0px 0 0;
					margin: 0px 0 0;
					background: none;
					width: 100%;
					position: relative;
					height: auto;
					.swiper-slide {
						cursor: pointer;
						border: 1px solid #eee;
						border-radius: 0px;
						padding: 10px;
						background: #fff;
						position: relative;
						box-sizing: border-box;
						img{
							object-fit: cover;
							width: 100%;
							height: 260px;
						}
						.name {
							padding: 0 0px;
							overflow: hidden;
							color: #333;
							white-space: nowrap;
							font-weight: 600;
							width: 100%;
							font-size: 15px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.price {
							padding: 0 0px;
							color: #f00;
							font-size: 16px;
							line-height: 1.5;
						}
						.time_item {
							padding: 0 0px;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.publisher_item {
							padding: 0 0px;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.like_item {
							padding: 0 0px;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.collect_item {
							padding: 0 0px;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.view_item {
							padding: 0 0px;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
					}
					.swiper-button-prev {
						background: rgba(0,0,0,.0);
						width: 48px;
						height: 68px;
					}
					.swiper-button-prev::after {
						color: #e61f4d;
						font-size: 18px;
					}
					.swiper-button-next {
						background: rgba(0,0,0,.0);
						width: 48px;
						height: 68px;
					}
								
					.swiper-button-next::after {
						color: #e61f4d;
						font-size: 18px;
					}
				}
			}
			.moreBtn {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 0px;
				margin: 90px auto 0;
				top: 0;
				background: none;
				display: flex;
				width: 160px;
				line-height: 48px;
				justify-content: center;
				position: absolute;
				right: 7%;
				.text {
					margin: 0 5px 0 0;
					color: #666;
					font-size: 16px;
					order: 2;
				}
				.icon {
					margin: 0 10px 0 0;
					color: #666;
					display: inline-block;
					width: auto;
					font-size: 18px;
					height: 7px;
				}
			}
		}
	}
</style>
