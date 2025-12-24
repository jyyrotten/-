import request from "@/utils/request.js";

export function listComment(pid){
    return request.get('/comment/list',{
        params:{
            pid:pid
        }
    })
}