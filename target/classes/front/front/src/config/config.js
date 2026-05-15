export default {
	baseUrl: 'http://localhost:8080/springbootko616592/',
	name: '/springbootko616592',
	indexNav: [
		{
			name: '商品信息',
			url: '/index/gaodianxinxi',
		},
		{
			name: '公告资讯',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '商品信息',
			refTable: 'gaodianfenlei',
			refColumn: 'gaodianfenlei',
		},
		{
			name: '公告资讯',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
