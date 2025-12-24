import request from "@/utils/request.js";

//查询当日的统计数量
export function selectDailyData(){
    return request.get('/dashboard/daily');
}

//查询当月的统计数量
export function selectMonthOrder(){
    return request.get('/dashboard/month_order');
}
//查询产品分类统计到饼图中展示
export function selectCategoriesCount(){
    return request.get('/dashboard/categories');
}