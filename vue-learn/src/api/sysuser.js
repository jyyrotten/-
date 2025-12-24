import request from '@/utils/request.js'

//查询所有用户
export function  listuser(params){
    return request.get('/sysUser/list02',{
         params: params
        //queryParams 作为参数接收调用方传递的查询参数对象，通常包含分页信息、搜索条件等数据
        //params 是由 axios 库提供的配置选项，axios 会自动将 params 对象中的键值对转换为 URL 查询字符串附加到请求 URL 上
    });
}
//删除用户

export function deleteuser (id){

    return request.delete(`/sysUser/${id}`)
}

//添加用户
export function adduser(data){
    return request.post('/sysUser',data)
}
//根据编号查询单个数据
export function getuser(id){
    return request.get(`/sysUser/${id}`);
}

//修改用户
export function updateuser(data){
    return request.put('/sysUser', data);
}

