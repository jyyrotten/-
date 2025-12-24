import request from "@/utils/request.js";

// 查询订单列表
export function listOrders(queryParams) {
    return request.get('/order/list', { params: queryParams });
}

// 更新订单
export function updateOrder(data) {
    return request.put('/order', data);
}

// 删除订单
export function deleteOrder(id) {
    return request.delete(`/order/${id}`);
}
