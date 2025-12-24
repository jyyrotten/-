import request from "@/utils/request.js";

//查询用户的农产品
export function ListRecommendProducts(){
    return request.get('/products/recommendList')
}

//查询商品信息
export function listProducts(queryParams){
    return request.get('/products/list',{
        params: queryParams
        //queryParams 作为参数接收调用方传递的查询参数对象，通常包含分页信息、搜索条件等数据
        //params 是由 axios 库提供的配置选项，axios 会自动将 params 对象中的键值对转换为 URL 查询字符串附加到请求 URL 上
    });
}

//查询单个商品
export function getProducts(id){
    return request.get('/products/'+id);
}

//添加商品

export function addProducts(data){
    return request.post('/products',data);
}
//修改商品
export function updateProducts(data){
    return request.put('/products',data);
}

//删除商品
export function deleteProducts(ids){
    return request.delete('/products/'+ids);

}