//获取用户信息
export function getUser(){
    let user=sessionStorage.getItem('login_user');
    if(user){
        return JSON.parse(user);
    }
return null;
}
//存储用户信息
export function storeUser(user){
    sessionStorage.setItem('login_user',JSON.stringify(user))
    //JSON.stringify； 来源: JavaScript 内置方法；作用: 将 JavaScript 对象转换为 JSON 字符串格式
    //setItem在浏览器会话存储中设置键值对数据
}

//移除用户信息
export function removeUser(){
    sessionStorage.removeItem('login_user');
}