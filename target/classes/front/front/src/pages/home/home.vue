<template>
	<div class="home-preview">




		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">公告资讯</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<div class="list list27 index-pv1">
				<div class="line"></div>
				<div class="news-body-left">
					<div v-if="index<Number(4)" class="list-item" v-for="(item,index) in newsList" :key="index" @click="toDetail('newsDetail', item)">
						<div class="infoBox">
							<div class="name">{{item.title}}</div>
							<div class="desc">{{item.introduction}}</div>
						</div>
						<div class="img"><img :src="baseUrl + item.picture"></div>
						<div class="jian">
							<i class="icon iconfont icon-jiantou08"></i>
						</div>
					</div>
				</div>
				<div class="news-body-right">
					<div @click="toDetail('newsDetail', item)" v-if="index>=Number(4)&&index<(Number(4) + Number(4))" class="list-item" v-for="(item,index) in newsList" :key="index">
						<div class="infoBox">
							<div class="name">{{item.title}}</div>
							<div class="desc">{{item.introduction}}</div>
						</div>
						<div class="img"><img :src="baseUrl + item.picture"></div>
						<div class="jian">
							<i class="icon iconfont icon-jiantou09"></i>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 新闻资讯 -->
		<!-- 商品推荐 -->
		<div id="animate_recommendgaodianxinxi" class="recommend animate__animated">
			<div class="recommend_title_box">
				<span class="recommend_title">商品信息推荐</span>
				<span class="recommend_subhead">{{'gaodianxinxi'.toUpperCase()}} RECOMMEND</span>
			</div>
			<div class="list list22 index-pv1">
				<div class="list-body-left" v-if="gaodianxinxiRecommend.length>0">
					<div class="list-item1" @click="toDetail('gaodianxinxiDetail', gaodianxinxiRecommend[0])">
						<img v-if="preHttp(gaodianxinxiRecommend[0].gaodiantupian)" :src="gaodianxinxiRecommend[0].gaodiantupian.split(',')[0]" alt="" />
						<img v-else :src="baseUrl + (gaodianxinxiRecommend[0].gaodiantupian?gaodianxinxiRecommend[0].gaodiantupian.split(',')[0]:'')" alt="" />
						<div class="name">{{gaodianxinxiRecommend[0].gaodianmingcheng}}</div>
						<div class="name">{{gaodianxinxiRecommend[0].gaodianfenlei}}</div>
					</div>
					<div class="list-item2" v-if="gaodianxinxiRecommend.length>1" @click="toDetail('gaodianxinxiDetail', gaodianxinxiRecommend[1])">
						<div class="img">
							<img v-if="preHttp(gaodianxinxiRecommend[1].gaodiantupian)" :src="gaodianxinxiRecommend[1].gaodiantupian.split(',')[0]" alt="" />
							<img v-else :src="baseUrl + (gaodianxinxiRecommend[1].gaodiantupian?gaodianxinxiRecommend[1].gaodiantupian.split(',')[0]:'')" alt="" />
						</div>
						<div class="infoBox">
							<div class="name">{{gaodianxinxiRecommend[1].gaodianmingcheng}}</div>
							<div class="name">{{gaodianxinxiRecommend[1].gaodianfenlei}}</div>
							<div class="price">￥{{gaodianxinxiRecommend[1].price}}</div>
							<div class="desc ql-snow ql-editor" v-html="gaodianxinxiRecommend[1].xiangqing"></div>

							<div class="bottom" >
								<span class="publisher">{{gaodianxinxiRecommend[1].shangjiamingcheng}}</span>
								<div class="time">{{gaodianxinxiRecommend[1].addtime.split(' ')[0]}}</div>
							</div>
							<div class="jian"></div>
					  </div>
					</div>
				</div>
				<div class="list-body-right">
					<div class="list-item1" v-if="gaodianxinxiRecommend.length>2" @click="toDetail('gaodianxinxiDetail', gaodianxinxiRecommend[2])">
						<div class="img">
							<img v-if="preHttp(gaodianxinxiRecommend[2].gaodiantupian)" :src="gaodianxinxiRecommend[2].gaodiantupian.split(',')[0]" alt="" />
							<img v-else :src="baseUrl + (gaodianxinxiRecommend[2].gaodiantupian?gaodianxinxiRecommend[2].gaodiantupian.split(',')[0]:'')" alt="" />
						</div>
						<div class="infoBox">
							<div class="name">{{gaodianxinxiRecommend[2].gaodianmingcheng}}</div>
							<div class="name">{{gaodianxinxiRecommend[2].gaodianfenlei}}</div>
							<div class="price">￥{{gaodianxinxiRecommend[2].price}}</div>
							<div class="desc ql-snow ql-editor" v-html="gaodianxinxiRecommend[2].xiangqing"></div>

							<div class="bottom">
								<span class="publisher">{{gaodianxinxiRecommend[2].shangjiamingcheng}}</span>
								<div class="time">{{gaodianxinxiRecommend[2].addtime.split(' ')[0]}}</div>
							</div>
							<div class="jian"></div>
						</div>
					</div>
					<div class="list-item2" v-if="gaodianxinxiRecommend.length>3" @click="toDetail('gaodianxinxiDetail', gaodianxinxiRecommend[3])">
						<div class="infoBox">
							<div class="name">{{gaodianxinxiRecommend[3].gaodianmingcheng}}</div>
							<div class="name">{{gaodianxinxiRecommend[3].gaodianfenlei}}</div>
							<div class="price">￥{{gaodianxinxiRecommend[3].price}}</div>
							<div class="desc ql-snow ql-editor" v-html="gaodianxinxiRecommend[3].xiangqing"></div>

							<div class="bottom">
								<span class="publisher">{{gaodianxinxiRecommend[3].shangjiamingcheng}}</span>
								<div class="time">{{gaodianxinxiRecommend[3].addtime.split(' ')[0]}}</div>
							</div>
							<div class="jian"></div>
						</div>
						<div class="img">
							<img v-if="preHttp(gaodianxinxiRecommend[3].gaodiantupian)" :src="gaodianxinxiRecommend[3].gaodiantupian.split(',')[0]" alt="" />
							<img v-else :src="baseUrl + (gaodianxinxiRecommend[3].gaodiantupian?gaodianxinxiRecommend[3].gaodiantupian.split(',')[0]:'')" alt="" />
						</div>
					</div>
					<div class="list-item3" v-if="gaodianxinxiRecommend.length>4" @click="toDetail('gaodianxinxiDetail', gaodianxinxiRecommend[4])">
						<div class="img">
							<img v-if="preHttp(gaodianxinxiRecommend[4].gaodiantupian)" :src="gaodianxinxiRecommend[4].gaodiantupian.split(',')[0]" alt="" />
							<img v-else :src="baseUrl + (gaodianxinxiRecommend[4].gaodiantupian?gaodianxinxiRecommend[4].gaodiantupian.split(',')[0]:'')" alt="" />
						</div>
						<div class="infoBox">
							<div class="name">{{gaodianxinxiRecommend[4].gaodianmingcheng}}</div>
							<div class="name">{{gaodianxinxiRecommend[4].gaodianfenlei}}</div>
							<div class="price">￥{{gaodianxinxiRecommend[4].price}}</div>
							<div class="desc ql-snow ql-editor" v-html="gaodianxinxiRecommend[4].xiangqing"></div>

							<div class="bottom">
								<span class="publisher">{{gaodianxinxiRecommend[4].shangjiamingcheng}}</span>
								<div class="time">{{gaodianxinxiRecommend[4].addtime.split(' ')[0]}}</div>
							</div>
							<div class="jian"></div>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('gaodianxinxi')">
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
				gaodianxinxiRecommend: [],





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
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},


			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_recommendgaodianxinxi',css:'animate__'},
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
					limit: (4) + Number(4),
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
				autoSortUrl = "gaodianxinxi/autoSort";
				if(localStorage.getItem('frontToken')) {
					autoSortUrl = "gaodianxinxi/autoSort2";
				}
				data = {
					page: 1,
					limit: 6,
					onshelves: 1,
				}
				data['sfsh'] = '是'
				this.$http.get(autoSortUrl, {params: data}).then(res => {
					if (res.data.code == 0) {
						this.gaodianxinxiRecommend = res.data.data.list;
					}
				});
			
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		padding: 0;
		margin: 0;
		flex-direction: column;
		display: flex;
		width: 100%;
		.news {
			padding: 30px calc(50% - 600px);
			margin: 0;
			background: linear-gradient(225.00deg, rgb(247, 184, 173),rgb(244, 246, 236) 100%);
			width: 100%;
			position: relative;
			order: 5;
			.news_title_box {
				padding: 0 0 0 50px;
				margin: 0 0 30px 0;
				background: url(http://codegen.caihongy.cn/20250205/be18496f0c3343f18de2224dbb538ed9.png) no-repeat left center;
				width: 100%;
				line-height: 43px;
				text-align: left;
				.news_title {
					color: #1B2233;
					font-weight: 600;
					font-size: 22px;
				}
				.news_subhead {
					margin: 0 0 10px;
					color: #999;
					display: none;
					width: 100%;
					font-size: 20px;
					line-height: 1.5;
					text-align: center;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 10px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1.1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list27 {
				padding: 0 40px;
				margin: 0 auto;
				display: flex;
				width: 100%;
				position: relative;
				.line {
					margin: 0 0 0 -4px;
					top: 50px;
					left: 50%;
					background: #7e7e7e10;
					width: 8px;
					position: absolute;
					height: calc(100% - 200px);
				}
				.news-body-left {
					margin: 0;
					width: 50%;
					.list-item {
						border: 1px solid #FFFFFF;
						cursor: pointer;
						margin: 0 0 60px;
						display: flex;
						width: calc(100% - 30px);
						justify-content: space-between;
						align-items: center;
						position: relative;
						transition: all 0.2s ease 0s;
						height: 186px;
						.infoBox {
							margin: 42px 38px;
							width: 207px;
							.name {
								overflow: hidden;
								color: #000;
								white-space: nowrap;
								font-weight: bold;
								font-size: 16px;
								text-overflow: ellipsis;
							}
							.desc {
								overflow: hidden;
								color: #616161;
								display: -webkit-box;
								font-size: 14px;
								line-height: 24px;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 4;
							}
						}
						.img {
							border: 1px solid #F4F5EB;
							width: 280px;
							transition: all 0.2s ease 0s;
							text-align: center;
							height: 186px;
							img {
								margin: 12px 0 0;
								object-fit: cover;
								width: 245px;
								transition: all 0.2s ease 0s;
								height: 158px;
							}
						}
						.jian {
							border: 1px solid #7e7e7e;
							margin: -15px 0 0;
							color: #7e7e7e;
							display: flex;
							line-height: 1;
							right: -46px;
							transition: all 0.2s ease 0s;
							border-radius: 50%;
							top: 50%;
							width: 30px;
							justify-content: center;
							align-items: center;
							position: absolute;
							height: 30px;
							.icon {
								color: inherit;
								font-size: 16px;
							}
						}
					}
					.list-item:hover {
						border: 1px solid #F4F5EB;
						.img {
							border: 1px solid #F4F5EB;
							background: #F4F5EB;
							img {
								transform: scale(1.05);
							}
						}
						.jian {
							border: 1px solid #F4F5EB;
							color: #fff;
							background: #F7B8AD;
							.icon {
							}
						}
					}
				}
				.news-body-right {
					margin: 120px 0 0;
					width: 50%;
					.list-item {
						border: 1px solid #FFFFFF;
						cursor: pointer;
						margin: 0 0 60px 30px;
						display: flex;
						width: calc(100% - 30px);
						justify-content: space-between;
						align-items: center;
						position: relative;
						transition: all 0.2s ease 0s;
						height: 186px;
						.infoBox {
							margin: 42px 38px;
							width: 207px;
							.name {
								overflow: hidden;
								color: #000;
								white-space: nowrap;
								font-weight: bold;
								font-size: 16px;
								text-overflow: ellipsis;
							}
							.desc {
								overflow: hidden;
								color: #616161;
								display: -webkit-box;
								font-size: 14px;
								line-height: 24px;
								-webkit-box-orient: vertical;
								-webkit-line-clamp: 4;
							}
						}
						.img {
							border: 1px solid #F4F5EB;
							width: 280px;
							transition: all 0.2s ease 0s;
							text-align: center;
							height: 186px;
							img {
								margin: 12px 0 0;
								object-fit: cover;
								width: 245px;
								transition: all 0.2s ease 0s;
								height: 158px;
							}
						}
						.jian {
							border: 1px solid #7e7e7e;
							margin: -15px 0 0;
							color: #7e7e7e;
							display: flex;
							line-height: 1;
							transition: all 0.2s ease 0s;
							border-radius: 50%;
							top: 50%;
							left: -46px;
							width: 30px;
							justify-content: center;
							align-items: center;
							position: absolute;
							height: 30px;
							.icon {
								color: inherit;
								font-size: 16px;
							}
						}
					}
					.list-item:hover {
						border: 1px solid #F4F5EB;
						.img {
							border: 1px solid #F4F5EB;
							background: #F4F5EB;
							img {
								transform: scale(1.05);
							}
						}
						.jian {
							border: 1px solid #F4F5EB;
							color: #fff;
							background: #F7B8AD;
							.icon {
							}
						}
					}
				}
			}
			.moreBtn {
				border: 1px solid #000000;
				cursor: pointer;
				margin: 0;
				top: 30px;
				color: #000;
				background: none;
				display: block;
				width: 160px;
				line-height: 43px;
				position: absolute;
				right: calc(50% - 600px);
				text-align: center;
				.text {
					color: inherit;
					font-size: 16px;
				}
				.icon {
					color: inherit;
					font-size: 16px;
				}
			}
		}
		.recommend {
			padding: 30px calc(50% - 600px);
			margin: 0;
			background: linear-gradient(225.00deg, rgb(247, 184, 173),rgb(244, 246, 236) 100%);
			width: 100%;
			position: relative;
			order: 2;
			.recommend_title_box {
				padding: 0 0 0 50px;
				margin: 0 0 30px 0;
				background: url(http://codegen.caihongy.cn/20250205/be18496f0c3343f18de2224dbb538ed9.png) no-repeat left center;
				width: 100%;
				line-height: 43px;
				text-align: left;
				.recommend_title {
					color: #1B2233;
					font-weight: 600;
					font-size: 22px;
				}
				.recommend_subhead {
					margin: 0 0 10px;
					color: #999;
					display: none;
					width: 100%;
					font-size: 20px;
					line-height: 1.5;
					text-align: center;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 10px, 0px);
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
			.list22 {
				margin: 30px auto;
				overflow: hidden;
				display: flex;
				width: 100%;
				justify-content: space-between;
				.list-body-left {
					width: 49.5%;
					.list-item1 {
						margin: 0 0 6px;
						overflow: hidden;
						display: block;
						width: 100%;
						position: relative;
						height: 390px;
						img {
							object-fit: cover;
							display: block;
							width: 100%;
							transition: all 0.3s;
							height: 100%;
						}
						.name {
							padding: 0 0 0 20px;
							z-index: 100;
							background-size: 100%;
							color: #fff;
							bottom: 0;
							display: none;
							font-size: 16px;
							line-height: 40px;
							box-sizing: border-box;
							overflow: hidden;
							left: 0;
							background: rgba(0,0,0,.2);
							width: 100%;
							position: absolute;
							height: 40px;
						}
					}
					.list-item1:hover {
						img {
							transform: scale(1.05);
						}
						.name {
						}
					}
					.list-item2 {
						display: flex;
						width: 100%;
						.img {
							z-index: 50;
							overflow: hidden;
							width: 50%;
							position: relative;
							height: 192px;
							img {
								object-fit: cover;
								display: block;
								width: 100%;
								transition: all 0.3s;
								height: 100%;
							}
						}
						.infoBox {
							padding: 0 11px 0 19px;
							z-index: 100;
							align-content: center;
							background: #F4F5EB;
							display: flex;
							width: 50%;
							align-items: center;
							position: relative;
							box-sizing: border-box;
							flex-wrap: wrap;
							height: 192px;
							.name {
								padding: 0 10px 0 0;
								margin: 0px 0 0;
								overflow: hidden;
								color: #404040;
								white-space: nowrap;
								font-weight: 900;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								color: #f00;
								width: 100%;
								font-size: 14px;
							}
							.desc {
								border: 1px dashed #dadada;
								padding: 5px 10px 0 0;
								margin: 5px 0 0;
								color: #808080;
								white-space: nowrap;
								font-size: 14px;
								line-height: 24px;
								text-overflow: ellipsis;
								box-sizing: border-box;
								overflow: hidden;
								width: 100%;
								border-width: 1px 0 0;
								height: 30px;
							}
							.bottom {
								margin: 10px 0 0;
								overflow: hidden;
								display: flex;
								width: 100%;
								justify-content: space-between;
								.publisher {
									color: #747474;
									width: calc(100% - 90px);
									font-size: 12px;
								}
								.time {
									color: #747474;
									display: inline;
									width: 80px;
									font-size: 12px;
									line-height: 28px;
									text-align: right;
									height: 28px;
								}
							}
							.jian {
								margin: -7px 0 0;
								clip-path: polygon(100% 1%, 100% 100%, 0% 50%);
								top: 50%;
								left: -9px;
								background: #f6f6f6;
								width: 9px;
								position: absolute;
								height: 14px;
							}
						}
					}
					.list-item2:hover {
						.img {
							img {
								transform: scale(1.05);
							}
						}
						.infoBox {
							background: #F7B8AD;
							.name {
								color: #fff;
							}
							.price {
								color: #fff;
							}
							.desc {
								color: #fff;
							}
							.bottom {
								.publisher {
									color: #fff;
								}
								.time {
									color: #fff;
								}
							}
							.jian {
								background: #339933;
							}
						}
					}
				}
				.list-body-right {
					width: 49.5%;
					.list-item1 {
						margin: 0 0 6px;
						display: flex;
						width: 100%;
						.img {
							z-index: 50;
							overflow: hidden;
							width: 50%;
							position: relative;
							height: 192px;
							img {
								object-fit: cover;
								display: block;
								width: 100%;
								transition: all 0.3s;
								height: 100%;
							}
						}
						.infoBox {
							padding: 0 11px 0 19px;
							z-index: 100;
							align-content: center;
							background: #F4F5EB;
							display: flex;
							width: 50%;
							align-items: center;
							position: relative;
							box-sizing: border-box;
							flex-wrap: wrap;
							height: 192px;
							.name {
								padding: 0 10px 0 0;
								margin: 0px 0 0;
								overflow: hidden;
								color: #404040;
								white-space: nowrap;
								font-weight: 900;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								color: #f00;
								font-size: 13px;
							}
							.desc {
								border: 1px dashed #dadada;
								padding: 5px 10px 0 0;
								margin: 5px 0 0;
								color: #808080;
								white-space: nowrap;
								font-size: 14px;
								line-height: 24px;
								text-overflow: ellipsis;
								box-sizing: border-box;
								overflow: hidden;
								width: 100%;
								border-width: 1px 0 0;
								height: 30px;
							}
							.bottom {
								margin: 35px 0 0;
								overflow: hidden;
								display: flex;
								width: 100%;
								justify-content: space-between;
								.publisher {
									color: #747474;
									width: calc(100% - 90px);
									font-size: 12px;
								}
								.time {
									color: #747474;
									display: inline;
									width: 80px;
									font-size: 12px;
									line-height: 28px;
									text-align: right;
									height: 28px;
								}
							}
							.jian {
								margin: -7px 0 0;
								clip-path: polygon(100% 1%, 100% 100%, 0% 50%);
								top: 50%;
								left: -9px;
								background: #f6f6f6;
								width: 9px;
								position: absolute;
								height: 14px;
							}
						}
					}
					.list-item1:hover {
						.img {
							img {
								transform: scale(1.05);
							}
						}
						.infoBox {
							background: #F7B8AD;
							.name {
								color: #fff;
							}
							.price {
								color: #fff;
							}
							.desc {
								color: #fff;
							}
							.bottom {
								.publisher {
									color: #fff;
								}
								.time {
									color: #fff;
								}
							}
							.jian {
								background: #339933;
							}
						}
					}
					.list-item2 {
						margin: 0 0 6px;
						display: flex;
						width: 100%;
						.img {
							z-index: 50;
							overflow: hidden;
							width: 50%;
							position: relative;
							height: 192px;
							img {
								object-fit: cover;
								display: block;
								width: 100%;
								transition: all 0.3s;
								height: 100%;
							}
						}
						.infoBox {
							padding: 0 11px 0 19px;
							z-index: 100;
							align-content: center;
							background: #F4F5EB;
							display: flex;
							width: 50%;
							align-items: center;
							position: relative;
							box-sizing: border-box;
							flex-wrap: wrap;
							height: 192px;
							.name {
								padding: 0 10px 0 0;
								margin: 0px 0 0;
								overflow: hidden;
								color: #404040;
								white-space: nowrap;
								font-weight: 900;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								color: #f00;
								font-size: 13px;
							}
							.desc {
								border: 1px dashed #dadada;
								padding: 5px 10px 0 0;
								margin: 5px 0 0;
								color: #808080;
								white-space: nowrap;
								font-size: 14px;
								line-height: 24px;
								text-overflow: ellipsis;
								box-sizing: border-box;
								overflow: hidden;
								width: 100%;
								border-width: 1px 0 0;
								height: 30px;
							}
							.bottom {
								margin: 35px 0 0;
								overflow: hidden;
								display: flex;
								width: 100%;
								justify-content: space-between;
								.publisher {
									color: #747474;
									width: calc(100% - 90px);
									font-size: 12px;
								}
								.time {
									color: #747474;
									display: inline;
									width: 80px;
									font-size: 12px;
									line-height: 28px;
									text-align: right;
									height: 28px;
								}
							}
							.jian {
								margin: -7px 0 0;
								clip-path: polygon(0% 0%, 100% 50%, 0% 100%);
								top: 50%;
								background: #f6f6f6;
								width: 9px;
								position: absolute;
								right: -9px;
								height: 14px;
							}
						}
					}
					.list-item2:hover {
						.img {
							img {
								transform: scale(1.05);
							}
						}
						.infoBox {
							background: #F7B8AD;
							.name {
								color: #fff;
							}
							.price {
								color: #fff;
							}
							.desc {
								color: #fff;
							}
							.bottom {
								.publisher {
									color: #fff;
								}
								.time {
									color: #fff;
								}
							}
							.jian {
								background: #339933;
							}
						}
					}
					.list-item3 {
						margin: 0 0 6px;
						display: flex;
						width: 100%;
						.img {
							z-index: 50;
							overflow: hidden;
							width: 50%;
							position: relative;
							height: 192px;
							img {
								object-fit: cover;
								display: block;
								width: 100%;
								transition: all 0.3s;
								height: 100%;
							}
						}
						.infoBox {
							padding: 0 11px 0 19px;
							z-index: 100;
							align-content: center;
							background: #F4F5EB;
							display: flex;
							width: 50%;
							align-items: center;
							position: relative;
							box-sizing: border-box;
							flex-wrap: wrap;
							height: 192px;
							.name {
								padding: 0 10px 0 0;
								margin: 0px 0 0;
								overflow: hidden;
								color: #404040;
								white-space: nowrap;
								font-weight: 900;
								width: 100%;
								font-size: 15px;
								line-height: 24px;
								text-overflow: ellipsis;
							}
							.price {
								color: #f00;
								font-size: 13px;
							}
							.desc {
								border: 1px dashed #dadada;
								padding: 5px 10px 0 0;
								margin: 5px 0 0;
								color: #808080;
								white-space: nowrap;
								font-size: 14px;
								line-height: 24px;
								text-overflow: ellipsis;
								box-sizing: border-box;
								overflow: hidden;
								width: 100%;
								border-width: 1px 0 0;
								height: 30px;
							}
							.bottom {
								margin: 35px 0 0;
								overflow: hidden;
								display: flex;
								width: 100%;
								justify-content: space-between;
								.publisher {
									color: #747474;
									width: calc(100% - 90px);
									font-size: 12px;
								}
								.time {
									color: #747474;
									display: inline;
									width: 80px;
									font-size: 12px;
									line-height: 28px;
									text-align: right;
									height: 28px;
								}
							}
							.jian {
								margin: -7px 0 0;
								clip-path: polygon(100% 1%, 100% 100%, 0% 50%);
								top: 50%;
								left: -9px;
								background: #f6f6f6;
								width: 9px;
								position: absolute;
								height: 14px;
							}
						}
					}
					.list-item3:hover {
						.img {
							img {
								transform: scale(1.05);
							}
						}
						.infoBox {
							background: #F7B8AD;
							.name {
								color: #fff;
							}
							.price {
								color: #fff;
							}
							.desc {
								color: #fff;
							}
							.bottom {
								.publisher {
									color: #fff;
								}
								.time {
									color: #fff;
								}
							}
							.jian {
								background: #339933;
							}
						}
					}
				}
			}
			.moreBtn {
				border: 1px solid #000000;
				cursor: pointer;
				margin: 0;
				top: 30px;
				color: #000;
				background: none;
				display: block;
				width: 160px;
				line-height: 43px;
				position: absolute;
				right: calc(50% - 600px);
				text-align: center;
				.text {
					color: inherit;
					font-size: 16px;
				}
				.icon {
					color: inherit;
					font-size: 16px;
				}
			}
		}
	}
</style>
