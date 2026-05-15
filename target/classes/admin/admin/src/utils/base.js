const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootko616592/",
            name: "springbootko616592",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootko616592/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "宠物交易管理系统"
        } 
    }
}
export default base
