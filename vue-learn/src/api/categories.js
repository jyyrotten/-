import request from "@/utils/request.js";

//查询所有农产品类别
export function listAllcategories(){
    return request.get('/categories/all');
}