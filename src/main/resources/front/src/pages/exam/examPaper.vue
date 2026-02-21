<template>
	<div :style='{"width":"100%","padding":"20px 7%","margin":"10px auto","position":"relative","background":"none"}'>
		<div class="section-title" :style='{"padding":"10px","borderColor":"#e61f4d","margin":"0 0 10px","color":"#333","textAlign":"center","display":"block","background":"#f6f6f6","borderWidth":"0 0 3px","width":"100%","lineHeight":"1.5","fontSize":"32px","borderStyle":"solid","fontWeight":"500"}'>试卷名称</div>
		<el-form :style='{"padding":"0 0 20px","margin":"10px auto","borderColor":"#ddd","alignItems":"center","flexWrap":"wrap","background":"none","borderWidth":"0 0 1px","display":"flex","width":"100%","borderStyle":"solid","justifyContent":"center","height":"auto"}' :inline="true" :model="formSearch" class="center-form-pv">
			<el-form-item :style='{"margin":"0 5px 0 0"}'>
				<div class="lable" v-if="true" :style='{"width":"auto","padding":"0","lineHeight":"42px","whiteSpace":"nowrap","color":"#333","display":"inline-block"}'>试卷名称：</div>
				<el-input v-model="formSearch.name" placeholder="试卷名称" @keydown.enter.native="getExamList(1)" clearable></el-input>
			</el-form-item>
			<el-button :style='{"cursor":"pointer","border":"0","padding":"0px 10px","margin":"0 10px 0 0","outline":"none","color":"#fff","borderRadius":"4px","background":"#e61f4d","width":"auto","fontSize":"14px","lineHeight":"42px","height":"42px"}' type="primary" @click="getExamList(1)"><i :style='{"color":"#fff","margin":"0 3px 0 0","fontSize":"14px"}' class="el-icon-search"></i>查询</el-button>
		</el-form>
		<el-table
			:data="tableData"
			style="width: 100%">
			<el-table-column
				label="试卷名称"
				prop="name">
			</el-table-column>
			<el-table-column
				label="考试时长">
				<template slot-scope="scope">
					{{ scope.row.time }}分钟
				</template>
			</el-table-column>
			<el-table-column
				label="创建时间"
				prop="addtime">
			</el-table-column>
			<el-table-column label="操作" width="150">
				<template slot-scope="scope">
					<el-button
					type="success"
					size="mini"
					@click="handleExam(scope.$index, scope.row)">考试</el-button>
				</template>
			</el-table-column>
		</el-table>
		
		<el-pagination
			background
			id="pagination" class="pagination"
			:pager-count="7"
			:page-size="pageSize"
			:page-sizes="pageSizes"
			prev-text="<"
			next-text=">"
			:hide-on-single-page="true"
			:layout='["total","prev","pager","next","sizes","jumper"].join()'
			:total="total"
			:style='{"padding":"0","margin":"20px auto","whiteSpace":"nowrap","color":"#333","textAlign":"center","width":"100%","fontSize":"16px","fontWeight":"500","order":"50"}'
			@current-change="curChange"
			@prev-click="prevClick"
			@size-change="sizeChange"
			@next-click="nextClick"
			></el-pagination>
		
	</div>
</template>

<script>
	export default {
		data() {
			return {
				layouts: '',
				tableData: [],
				total: 1,
				pageSize: 10,
				pageSizes: [],
				totalPage: 1,
				formSearch: {}
			}
		},
		created() {
			this.getExamList(1);
		},
		methods: {
			getExamList(page) {
				let params = {page, limit: this.pageSize, status: '1',sort: 'addtime',order: 'desc'}
				if(this.formSearch.name){
					params['name'] = `%${this.formSearch.name}%`
				}
				let user = JSON.parse(localStorage.getItem('sessionForm'))
				this.$http.get('exampaper/list', {params: params}).then(res => {
					if (res.data.code == 0) {
						this.tableData = res.data.data.list;
						this.total = res.data.data.total;
						this.pageSize = Number(res.data.data.pageSize);
						this.totalPage = res.data.data.totalPage;
						if(this.pageSizes.length==0){
							this.pageSizes = [this.pageSize, this.pageSize*2, this.pageSize*3, this.pageSize*5];
						}
					}
				});
			},
		  sizeChange(size){
			this.pageSize = size
			this.getList(1);
		  },
			curChange(page) {
				this.getExamList(page);
			},
			prevClick(page) {
				this.getExamList(page);
			},
			nextClick(page) {
				this.getExamList(page);
			},
			async handleExam(index, row) {
				let num = 0
				if(row.examnum>0) {
					await this.$http.get('examrecord/groupby',{params: {
						paperid: row.id,
						userid: Number(localStorage.getItem('frontUserid'))
					}}).then(rs=>{
						num = rs.data.data.list.length
					})
					if(num>=row.examnum) {
						this.$message.error('超过当前考试最大次数！')
						return false
					}
				}
				this.$router.push({path: '/exam', query: {id: row.id, time: row.time}})
			},
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.section {
		width: 900px;
		margin: 0 auto;
	}
	.center-form-pv .el-input {
		width: auto;
	}

  
</style>
