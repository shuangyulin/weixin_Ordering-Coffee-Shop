const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot56v41c6q/",
            name: "springboot56v41c6q",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot56v41c6q/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于微信小程序的咖啡店点餐系统"
        } 
    }
}
export default base
