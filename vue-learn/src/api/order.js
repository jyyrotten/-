import request from '@/utils/request.js';

export function addOrders(data) {
    return request.post('/order', data);
}
export function listOrders(queryParams) {
    return request.get( "/order/list" ,{
        params: queryParams
    })
}
