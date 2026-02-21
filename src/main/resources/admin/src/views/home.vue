<template>
	<div class="home-content" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
		<!-- title -->
		<div id="home-title" class="home-title animate__animated">
			<div class="titles" >
				<span>欢迎使用</span>
				{{this.$project.projectName}}
			</div>
		</div>
		<!-- statis -->
		<div class="statis-box">
			<div id="statis1" class="statis1 animate__animated" v-if="isAuth('yuyuexinxi','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-liulan12"></span>
				</div>
				<div class="right">
					<div class="num">{{yuyuexinxiCount}}</div>
					<div class="name">预约信息总数</div>
				</div>
			</div>
			<div id="statis2" class="statis2 animate__animated" v-if="isAuth('xinliwenzhang','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-liulan12"></span>
				</div>
				<div class="right">
					<div class="num">{{xinliwenzhangCount}}</div>
					<div class="name">心理文章总数</div>
				</div>
			</div>
			<div id="statis3" class="statis3 animate__animated" v-if="isAuth('xinqingriji','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-liulan12"></span>
				</div>
				<div class="right">
					<div class="num">{{xinqingrijiCount}}</div>
					<div class="name">心情日记总数</div>
				</div>
			</div>
		</div>
		<!-- statis -->
		<div id="news-box" class="news-box animate__animated">
			<div class="news-title">
				系统公告
			</div>
			<div class="news-list">
				<div class="news-item" v-for="(item,index) in newsList" :index="index" @click="newsDetailClick(item)">
					<div class="news-text">
						{{item.title}}
					</div>
					<div class="news-img-box">
						<img :src="item.picture?($base.url + item.picture.split(',')[0]):''" alt="">
					</div>
					<div class="news-desc">
						{{item.introduction}}
					</div>
					<div class="news-time">
						{{item.addtime}}
					</div>
				</div>
			</div>
		</div>
		<el-dialog :visible.sync="newsVisible" title="系统公告" :append-to-body="true" width="60%">
			<div style="width: 100%;text-align: center;font-size: 20px;color: #000;padding: 0 0 20px;font-weight: bold;">{{newsDetail.title}}</div>
			<div style="width: 100%;">
				<div class="ql-snow ql-editor" v-html="newsDetail.content"></div>
			</div>
		</el-dialog>
	
		<!-- echarts -->
		<!-- 5 -->
		<div class="type5">
			<div class="echarts1 animate__animated" v-if="isAuth('yuyuexinxi','首页统计',2)">
				<div id="yuyuexinxiChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts2 animate__animated" v-if="isAuth('yuyuexinxi','首页统计',2)">
				<div id="yuyuexinxiChart2" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts3 animate__animated" v-if="isAuth('yuyuexinxi','首页统计',2)">
				<div id="yuyuexinxiChart3" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts4 animate__animated" v-if="isAuth('xinliwenzhang','首页统计',2)">
				<div id="xinliwenzhangChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts5 animate__animated" v-if="isAuth('xinqingriji','首页统计',2)">
				<div id="xinqingrijiChart1" style="width: 100%;height: 100%"></div>
			</div>
		</div>
		<!-- echarts -->
	</div>
</template>
<script>
import 'animate.css'
//5
import router from '@/router/router-static'
import * as echarts from 'echarts'
export default {
	data() {
		return {
			yuyuexinxiCount: 0,
			xinliwenzhangCount: 0,
			xinqingrijiCount: 0,
			line: {"backgroundColor":"transparent","yAxis":{"axisLabel":{"borderType":"solid","rotate":0,"padding":0,"shadowOffsetX":0,"margin":15,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"width":"","fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#666","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,0.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"xAxis":{"axisLabel":{"borderType":"solid","rotate":30,"padding":0,"shadowOffsetX":0,"margin":10,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"truncate","borderRadius":0,"borderWidth":0,"width":120,"interval":0,"fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":false},"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"color":["#698AE5","#2A345B","#A4D348","#4FB7F1","#2CD89E","#89e6d8","#4495ac","#9a60b4","#ea7ccc"],"legend":{"padding":0,"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"orient":"horizontal","shadowBlur":0,"bottom":"auto","itemHeight":14,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"80%","itemWidth":20,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{"animationDuration":6000,"symbol":"image://http://codegen.caihongy.cn/20251017/1c88d9cb94ce458fb6e481abb0d74998.png","label":{"color":"#725BFF","show":false,"position":"top"},"symbolSize":[20,15],"symbolOffset":[0,1],"animation":true},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"borderType":"solid","padding":0,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"}},
			bar: {"backgroundColor":"transparent","yAxis":{"axisLabel":{"borderType":"solid","rotate":0,"padding":0,"shadowOffsetX":0,"margin":12,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"width":"","fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#666","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,0.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"xAxis":{"axisLabel":{"borderType":"solid","rotate":30,"padding":0,"shadowOffsetX":0,"margin":10,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"truncate","borderRadius":0,"borderWidth":0,"width":120,"interval":0,"fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":false},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"color":["#698AE5","#2A345B","#A4D348","#BD8CE8","#C500FF","#FD0B6A","#9ADBC4","#FFAA00","#000000"],"legend":{"padding":0,"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"orient":"horizontal","shadowBlur":0,"bottom":"auto","itemHeight":14,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"80%","itemWidth":20,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"grid":{"right":"20","top":"60","left":"20","bottom":"20","containLabel":true},"series":{"barWidth":"12px","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#f2f8d4","shadowOffsetY":0,"color":{"x":0,"y":0,"y2":1,"x2":0,"global":false,"colorStops":[{"offset":0,"color":"#2D3761"},{"offset":1,"color":"#698AE5"}],"type":"linear"},"shadowBlur":0,"borderWidth":0,"barBorderRadius":[24,24,0,0],"opacity":1,"shadowColor":"#000"},"colorBy":"data","label":{"formatter":"","show":true,"position":"top"},"barCategoryGap":"30%"},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"borderType":"solid","padding":0,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"subtext":"","shadowBlur":0,"bottom":"auto","show":true,"right":"auto","subtextStyle":{"padding":[5,0,0,0],"borderColor":"red","color":"red","borderWidth":10},"top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"},"base":{"animate":false,"interval":2000}},
			pie: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#698AE5","#2A345B","#A4D348","#BD8CE8","#C500FF","#FD0B6A","#9ADBC4","#FFAA00","#000000"],"title":{"borderType":"solid","padding":[5,0,0,0],"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":14,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"},"legend":{"padding":[5,0,0,0],"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"orient":"horizontal","shadowBlur":0,"bottom":"auto","itemHeight":2,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":0,"top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"80%","itemWidth":2,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{"itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"color":"","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"#8838FF"},"label":{"borderType":"solid","rotate":0,"padding":0,"textBorderWidth":0,"backgroundColor":"transparent","borderColor":"#666","color":"inherit","show":true,"textShadowColor":"transparent","distanceToLabelLine":5,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"fontSize":12,"lineHeight":18,"textShadowOffsetX":0,"position":"outside","textShadowOffsetY":0,"textBorderType":"solid","textBorderColor":"#666","textShadowBlur":0},"labelLine":{"show":true,"length":10,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"#8838FF","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"#8838FF"},"length2":14,"smooth":false}}},
			funnel: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#698AE5","#2A345B","#A4D348","#BD8CE8","#C500FF","#FD0B6A","#9ADBC4","#FFAA00","#000000"],"title":{"borderType":"solid","padding":2,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"center","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"#ccc","textShadowBlur":0},"shadowColor":"transparent"},"legend":{"padding":5,"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"orient":"vertical","shadowBlur":0,"bottom":"auto","itemHeight":2,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"left","borderWidth":0,"width":"auto","itemWidth":2,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":20,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{"itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#000","shadowOffsetY":0,"color":"","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"#000"},"label":{"borderType":"solid","rotate":0,"padding":0,"textBorderWidth":0,"backgroundColor":"transparent","borderColor":"#fff","color":"","show":true,"textShadowColor":"transparent","distanceToLabelLine":5,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"fontSize":12,"lineHeight":18,"textShadowOffsetX":0,"position":"outside","textShadowOffsetY":0,"textBorderType":"solid","textBorderColor":"#fff","textShadowBlur":0},"labelLine":{"show":true,"length":10,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"#000"},"length2":14,"smooth":false}}},
			boardBase: {"funnelNum":8,"lineNum":8,"radarNum":8,"gaugeNum":8,"barNum":8,"pieNum":8},
			gauge: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#698AE5","#2A345B","#A4D348","#BD8CE8","#C500FF","#FD0B6A","#9ADBC4","#FFAA00","#000000"],"title":{"top":"top","left":"left","textStyle":{"fontSize":14,"lineHeight":24,"color":"#333","fontWeight":600}},"series":{"pointer":{"offsetCenter":[0,"10%"],"icon":"path://M2.9,0.7L2.9,0.7c1.4,0,2.6,1.2,2.6,2.6v115c0,1.4-1.2,2.6-2.6,2.6l0,0c-1.4,0-2.6-1.2-2.6-2.6V3.3C0.3,1.9,1.4,0.7,2.9,0.7z","width":8,"length":"80%"},"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"opacity":0.5,"shadowBlur":1,"shadowColor":"#000"},"roundCap":true},"anchor":{"show":true,"itemStyle":{"color":"inherit"},"size":18,"showAbove":true},"emphasis":{"disabled":false},"progress":{"show":true,"roundCap":true,"overlap":true},"splitNumber":25,"detail":{"formatter":"{value}","backgroundColor":"inherit","color":"#fff","borderRadius":3,"width":20,"fontSize":12,"height":10},"title":{"fontSize":14},"animation":true}},
			radar: {"backgroundColor":"transparent","radar":{"shape":"circle"},"color":["#698AE5","#2A345B","#A4D348","#7690cb","#49ada0","#5BBAEC","#a68a28","#EE142F","#FFE9E9"],"legend":{"padding":5,"itemGap":5,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"orient":"vertical","shadowBlur":0,"bottom":"auto","itemHeight":4,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"auto","itemWidth":4,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"top":"top","left":"left","textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":14,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0}}},
			newsList: [],
			newsDetail: {},
			newsVisible: false,
			indexBgUrl: '',
			indexLogoUrl: '',
		};
	},
	mounted(){
		this.init();
		this.getyuyuexinxiCount();
		if(this.isAuth('yuyuexinxi','首页统计',2)){
			this.yuyuexinxiChat1();
		}
		if(this.isAuth('yuyuexinxi','首页统计',2)){
			this.yuyuexinxiChat2();
		}
		if(this.isAuth('yuyuexinxi','首页统计',2)){
			this.yuyuexinxiChat3();
		}
		this.getxinliwenzhangCount();
		if(this.isAuth('xinliwenzhang','首页统计',2)){
			this.xinliwenzhangChat1();
		}
		this.getxinqingrijiCount();
		if(this.isAuth('xinqingriji','首页统计',2)){
			this.xinqingrijiChat1();
		}
		window.addEventListener('scroll', this.handleScroll)
		setTimeout(()=>{
			this.handleScroll()
		},100)
	},
	created() {
		this.$http.get('config/info?name=bIndexBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.$http.get('config/info?name=bHomeLogo',).then(rs=>{this.indexLogoUrl = rs.data.data?rs.data.data.value:''})
	},
	computed: {
		sessionForm() {
			return JSON.parse(this.$storage.getObj('userForm'))
		},
		avatar(){
			return this.$storage.get('headportrait')?this.$storage.get('headportrait'):''
		},
	},
	methods:{
		handleScroll() {
			let arr = [
				{id:'home-title',css:'animate__'},
				{id:'statis1',css:'animate__'},
				{id:'statis2',css:'animate__'},
				{id:'statis3',css:'animate__'},
				{id:'news-box',css:'animate__'},
				{id:'yuyuexinxiChart1',css:'animate__'},
				{id:'yuyuexinxiChart2',css:'animate__'},
				{id:'yuyuexinxiChart3',css:'animate__'},
				{id:'xinliwenzhangChart1',css:'animate__'},
				{id:'xinqingrijiChart1',css:'animate__'},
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
		// 统计图动画
		myChartInterval(type, xAxisData, seriesData, myChart) {
			this.$nextTick(() => {
				setInterval(() => {
					let xAxis = xAxisData.shift()
					xAxisData.push(xAxis)
					let series = seriesData.shift()
					seriesData.push(series)
				
					if (type == 1) {
						myChart.setOption({
							xAxis: [{
								data: xAxisData
							}],
							series: [{
								data: seriesData
							}]
						});
					}
					if (type == 2) {
						myChart.setOption({
							yAxis: [{
								data: xAxisData
							}],
							series: [{
								data: seriesData
							}]
						});
					}
				}, $template2.back.board.bar.base.interval);
			})
		},
		changeStatQuery(arr) {
			if(arr.length==1) {
				if(arr[0] == 'users'&&this.$storage.get("sessionTable")=='users') {
					return true
				}
			}
			let role = this.$storage.get('role')
			for(let x in arr) {
				if(arr[x] == role) {
					return true
				}
			}
			return false
		},
		init(){
			if(this.$storage.get('Token')){
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code != 0) {
						router.push({ name: 'login' })
					}
				});
			}else{
				router.push({ name: 'login' })
			}
			this.getNewsList()
		},
		getNewsList(){
			let params = {
				page: 1,
				limit: 4,
				sort: 'addtime',
				order: 'desc',
			}
			this.$http({
				url: `news/list`,
				method: "get",
				params: params
			}).then(res => {
				if(res.data&&res.data.code==0){
					this.newsList = res.data.data.list
				}
			});
		},
		newsDetailClick(row){
			this.newsDetail = row
			this.newsVisible = true
		},
		getyuyuexinxiCount() {
			this.$http({
				url: `yuyuexinxi/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.yuyuexinxiCount = data.data
				}
			})
		},
		yuyuexinxiChat1(e=null) {
			this.$nextTick(()=>{
				var yuyuexinxiChart1 = echarts.init(document.getElementById("yuyuexinxiChart1"),'macarons');
				let params = {
				}
				this.$http({
					url: "yuyuexinxi/group/yonghuxingming",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].yonghuxingming);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].yonghuxingming
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '用户预约次数'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let xAxisObj = this.bar.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.bar.yAxis
						yAxisObj.type = 'value'
						let seriesObj = {
							data: yAxis,
							type: 'bar',
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid
						
						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						yuyuexinxiChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							yuyuexinxiChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		yuyuexinxiChat2(e=null) {
			this.$nextTick(()=>{

				var yuyuexinxiChart2 = echarts.init(document.getElementById("yuyuexinxiChart2"),'macarons');
				let params = {
				}
				this.$http({
					url: "yuyuexinxi/group/zixunshixingming",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].zixunshixingming);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].zixunshixingming
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '咨询师被预约次数'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let xAxisObj = this.bar.xAxis
						xAxisObj.type = 'value'
						
						let yAxisObj = this.bar.yAxis
						yAxisObj.type = 'category'
						yAxisObj.data = xAxis
						let seriesObj = {
							data: yAxis,
							type: 'bar',
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid

						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj],
							grid: gridObj
						};
						// 使用刚指定的配置项和数据显示图表。
						yuyuexinxiChart2.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							yuyuexinxiChart2.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		yuyuexinxiChat3(e=null) {
			this.$nextTick(()=>{

				var yuyuexinxiChart3 = echarts.init(document.getElementById("yuyuexinxiChart3"),'macarons');
				let params = {
				}
				this.$http({
					url: "yuyuexinxi/group/zixunleixing",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.pieNum){
								break;
							}
							xAxis.push(res[i].zixunleixing);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].zixunleixing
							})
						}
						var option = {};
						let titleObj = this.pie.title
						titleObj.text = '预约类型'
						
						const legendObj = this.pie.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c} ({d}%)'}
						tooltipObj = Object.assign(tooltipObj , this.pie.tooltip?this.pie.tooltip:{})
						
						let seriesObj = {
							type: 'pie',
							radius: ['25%', '55%'],
							center: ['50%', '60%'],
							data: pArray,
							emphasis: {
								itemStyle: {
									shadowBlur: 10,
									shadowOffsetX: 0,
									shadowColor: 'rgba(0, 0, 0, 0.5)'
								}
							}
						}
						seriesObj = Object.assign(seriesObj , this.pie.series)
						const gridObj = this.pie.grid
						
						option = {
							backgroundColor: this.pie.backgroundColor,
							color: this.pie.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							series: [seriesObj],
							grid: gridObj
						};
						// 使用刚指定的配置项和数据显示图表。
						yuyuexinxiChart3.setOption(option);
						//根据窗口的大小变动图表
						window.onresize = function() {
							yuyuexinxiChart3.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},
		getxinliwenzhangCount() {
			this.$http({
				url: `xinliwenzhang/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.xinliwenzhangCount = data.data
				}
			})
		},
		xinliwenzhangChat1(e=null) {
			this.$nextTick(()=>{
				var xinliwenzhangChart1 = echarts.init(document.getElementById("xinliwenzhangChart1"),'macarons');
				let params = {
				}
				this.$http({
					url: "xinliwenzhang/group/wenzhangfenlei",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.pieNum){
								break;
							}
							xAxis.push(res[i].wenzhangfenlei);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].wenzhangfenlei
							})
						}
						var option = {};
						let titleObj = this.pie.title
						titleObj.text = '文章分类'
						
						const legendObj = this.pie.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c} ({d}%)'}
						tooltipObj = Object.assign(tooltipObj , this.pie.tooltip?this.pie.tooltip:{})
						
						let seriesObj = {
							type: 'pie',
							radius: ['25%', '55%'],
							center: ['50%', '60%'],
							data: pArray,
							emphasis: {
								itemStyle: {
									shadowBlur: 10,
									shadowOffsetX: 0,
									shadowColor: 'rgba(0, 0, 0, 0.5)'
								}
							}
						}
						seriesObj = Object.assign(seriesObj , this.pie.series)
						const gridObj = this.pie.grid
						option = {
							backgroundColor: this.pie.backgroundColor,
							color: this.pie.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						xinliwenzhangChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							xinliwenzhangChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		getxinqingrijiCount() {
			this.$http({
				url: `xinqingriji/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.xinqingrijiCount = data.data
				}
			})
		},
		xinqingrijiChat1(e=null) {
			this.$nextTick(()=>{
				var xinqingrijiChart1 = echarts.init(document.getElementById("xinqingrijiChart1"),'macarons');
				let params = {
				}
				this.$http({
					url: "xinqingriji/group/xinqing",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].xinqing);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].xinqing
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '心情'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let seriesObj = {
							data: yAxis,
							type: 'bar',
							coordinateSystem: 'polar',
							label: {
								show: true,
								position: 'middle',
								formatter: '{b}: {c}'
							}
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid
						
						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							polar: {
								radius: [0, '80%']
							},
							angleAxis: {
								// max: 'auto',
								startAngle: 75
							},
							radiusAxis: {
								type: 'category',
								data: xAxis
							},
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						xinqingrijiChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							xinqingrijiChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


	}
};
</script>
<style lang="scss" scoped>
	.home-content {
		padding: 0 30px 30px 20px ;
		align-content: flex-start;
		background: url(http://codegen.caihongy.cn/20251011/76e798ec7ea148e2a8763180b7ccc382.png) no-repeat center center / 100% 100%;
		display: flex;
		width: 100%;
		min-height: 100vh;
		align-items: flex-start;
		flex-wrap: wrap;
		.home-title {
			padding: 10px 0 0;
			box-shadow: none;
			margin: 10px 0 0;
			display: none;
			width: 100%;
			justify-content: center;
			align-items: center;
			transition: 0.3s;
			.titles {
				padding: 0;
				color: #333;
				font-size: 30px;
				line-height: 60px;
				span {
				}
			}
		}
		.home-title:hover {
			transform: translate3d(0, 0px, 0);
		}
		.statis-box {
			margin: 20px 0;
			background: none;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			flex-wrap: wrap;
			.statis1 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis1:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis2 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis2:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis3 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis3:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis4 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis4:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis5 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis5:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis6 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis6:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis7 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis7:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis8 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis8:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis9 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis9:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
			.statis10 {
				border:  1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 25px 0;
				margin: 10px;
				color: #fff;
				background:  linear-gradient( 180deg, #99B4EB 0%, #2C3C6F 100%);
				display: flex;
				width: calc(18% - 20px);
				align-items: center;
				transition: 0.3s;
				height: auto;
				.left {
					margin: 50px 0 0 0;
					background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png) no-repeat center center / 100% 100%;
					display: none;
					width: 84px;
					justify-content: center;
					align-items: center;
					height: 64px;
					order: 2;
					.iconfont {
						border-radius: 0;
						padding: 0;
						color: #599BFF;
						background: none;
						font-weight: bold;
						display: none;
						width: 48px;
						font-size: 32px;
						line-height: 40px;
						text-align: center;
						height: 40px;
					}
				}
				.right {
					display: flex;
					flex-wrap: wrap;
					.num {
						color: inherit;
						font-weight: bold;
						display: flex;
						width: 100%;
						font-size: 45px;
						justify-content: center;
						order: 2;
					}
					.name {
						color: inherit;
						font-weight: 400;
						display: flex;
						width: 100%;
						font-size: 16px;
						justify-content: center;
					}
				}
			}
			.statis10:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
				color: #2A345B;
				background: linear-gradient( 180deg, #D1E8C0 0%, #A4D348 100%);
			}
		}
		.news-box {
			border: 0;
			padding: 0;
			margin: 20px 0 20px 0;
			display: flex;
			transition: 0.3s;
			border-radius: 50px 0px 36px 0px;
			flex-direction: column;
			background: #C2D7F2;
			width: 100%;
			justify-content: center;
			align-items: center;
			order: 2;
			height: auto;
			.news-title {
				border-radius: 35px 0 30px 0;
				padding: 0 30px;
				margin: 0;
				color: #E5EFFC;
				background: url(http://codegen.caihongy.cn/20251011/f754451b137340b9b35432f1439bd59a.png) no-repeat right center  /  auto 100%,#698ae5;
				font-weight: 600;
				width: 100%;
				font-size: 18px;
				line-height: 85px;
				height: 85px;
			}
			.news-list {
				padding: 20px 20px;
				display: flex;
				width: 100%;
				border-width: 0;
				justify-content: space-between;
				align-items: center;
				flex-wrap: wrap;
			}
			.news-item {
				cursor: pointer;
				padding: 0;
				margin: 10px 0;
				background: none;
				display: flex;
				width: calc(100% - 0px);
				border-color: #eee;
				border-width: 0 0 1px 0;
				justify-content: space-between;
				align-items: center;
				border-style: solid;
				height: 44px;
				.news-text {
					overflow: hidden;
					color: #000000;
					white-space: nowrap;
					flex: 1;
					font-weight: 400;
					width: 100%;
					font-size: 16px;
					line-height: 2;
					text-overflow: ellipsis;
				}
				.news-img-box {
					margin: 0 10px 0 0;
					overflow: hidden;
					display: none;
					width: auto;
					height: auto;
					img {
						object-fit: cover;
						width: 60px;
						height: 60px;
					}
				}
				.news-desc {
					overflow: hidden;
					color: #666;
					white-space: nowrap;
					flex: 1;
					display: none;
					width: 100%;
					text-overflow: ellipsis;
				}
				.news-time {
					padding: 2px 8px;
					color: #666;
					font-weight: 400;
					font-size: 14px;
				}
			}
		}
		.news-box:hover {
			box-shadow: 0 3px 0px rgba(0,0,0,.1);
			transform: translate3d(0, -6px, 0);
			z-index: 1;
		}
		// echarts5
		.type5 {
			padding: 0;
			align-content: flex-start;
			background: none;
			display: flex;
			width: 100%;
			justify-content: space-between;
			flex-wrap: wrap;
			height: auto;
			.echarts1 {
				border: 1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 20px;
				margin: 10px;
				background: #C2D7F2;
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts1:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
			}
			.echarts2 {
				border: 1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 20px;
				margin: 10px;
				background: #C2D7F2;
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts2:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
			}
			.echarts3 {
				border: 1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 20px;
				margin: 10px;
				background: #C2D7F2;
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts3:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
			}
			.echarts4 {
				border: 1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 20px;
				margin: 10px;
				background: #C2D7F2;
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts4:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
			}
			.echarts5 {
				border: 1px solid #FFFFFF;
				border-radius: 36px 0px 36px 0px;
				padding: 20px;
				margin: 10px;
				background: #C2D7F2;
				width: 100%;
				transition: 0.3s;
				height: 400px;
			}
			.echarts5:hover {
				transform: translate3d(0, -6px, 0);
				z-index: 1;
			}
		}
	}
	
	.echarts-flag-2 {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
		padding: 10px 20px;
		background: rebeccapurple;
	
		&>div {
			width: 32%;
			height: 300px;
			margin: 10px 0;
			background: rgba(255,255,255,.1);
			border-radius: 8px;
			padding: 10px 20px;
		}
	}
	.animate__animated {
		animation-fill-mode: none;
	}
</style>
