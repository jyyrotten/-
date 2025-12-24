import request from "@/utils/request.js";

export function addCart(data){
    return request.post('/cart',data)
}

export function listCarts(queryParams){
    return request.get('/cart/list',{
        params: queryParams
        //queryParams 作为参数接收调用方传递的查询参数对象，通常包含分页信息、搜索条件等数据
        //params 是由 axios 库提供的配置选项，axios 会自动将 params 对象中的键值对转换为 URL 查询字符串附加到请求 URL 上
    })
}

export function deleteCart(ids){
    return request.delete('/cart/'+ids)
}