import axios from "axios";
import {ElMessage} from "element-plus";
//创建一个axios实例

const request=axios.create({
    baseURL:"http://localhost:8080",
    timeout:30000
})
//request拦截器:一般在这里可以添加请求头信息
request.interceptors.request.use(
    (config)=>{
        //箭头函数保持this指向：箭头函数不绑定自己的this，继承外层作用域的this值
        // 回调函数：用于axios拦截器的回调处理，分别处理请求前和响应后的逻辑
        // 参数处理：(config)=>接收请求配置参数，response=>接收响应数据参数
        // 异步处理：配合Promise使用，处理异步HTTP请求的各个阶段
        // 这是现代JavaScript中处理异步操作和回调函数的常用方式。

        //添加请求头
        let user=sessionStorage.getItem("login_user");
        if(user){
            user=JSON.parse(sessionStorage.getItem("login_user"));
            //sessionStorage.getItem("login_user"):
            // 从浏览器会话存储中获取键为 "login_user" 的字符串值
            // 返回的是存储的用户信息字符串
            // JSON.parse():
            // 将从 sessionStorage 获取的 JSON 字符串解析为 JavaScript 对象
            // 使存储的用户数据能够以对象形式访问
            config.headers['token']=user.token;
        }
        return config
    },

        error=>{
        return Promise.reject(error);
        //Promise.reject(error):
            // 作用: 将错误继续向下传递
            // 用途: 确保调用方能够接收到并处理该错误
        },
);

//response拦截器:一般在这里处理返回的数据,简化响应结果，处理404,500给出提示
request.interceptors.response.use(
    response=>{
        //对返回的数据进行处理
        let res=response.data;
        //response.data从axios响应对象中获取实际的响应数据
        //判断服务端返回的数据格式是否为JSON，不是就转换为JSON格式
        if(typeof res === 'string'){
            res=res?JSON.parse(res):res;
        }
        return res;
    },
    error=>{
        if(error.response.status === 404){
            ElMessage.error("未找到请求接口");
        }
        else if(error.response.status === 500){
           ElMessage.error("接口调用异常，请查看后台接口日志");
        }
        else{
            ElMessage.error(error.message);
        }
        return Promise.reject(error);
    },
);

// 批量导出的通用方法
//params传递给后端接口的参数对象，如搜索条件、分页信息等
export function download(url, params)
{
    const base_url = import.meta.env.VITE_API_BASE_URL;
    // 构建查询参数
    let searchParam = new URLSearchParams();//创建URL查询参数构建器实例
    for(let key in params) {
        searchParam.append(key, params[key]);
        //searchParam.append():
        // 作用: URLSearchParams 对象的方法，用于添加键值对参数
        // 用途: 将参数添加到URL查询字符串中
        //key:作为查询参数的键名
        //params[key]:作为查询参数的值

    }
    let user=sessionStorage.getItem("login_user");
    //从浏览器的 sessionStorage 中获取键为 "login_user" 的存储项
    if(user){
        user=JSON.parse(sessionStorage.getItem("login_user"));
        searchParam.append("token", user.token)
    }
    window.location = base_url + url + "?" + searchParam.toString();
    //window.location:
    // 作用: 浏览器全局对象，用于获取或设置当前页面的URL
    // 用途: 通过设置新的URL来触发页面跳转或文件下载
    // base_url:
    // 作用: API基础URL地址
    // url:
    // 作用: 具体的接口路径
    // 用途: 与 base_url 拼接形成完整的服务端接口地址
    // searchParam.toString():
    // 作用: 将 URLSearchParams 对象转换为URL查询字符串格式
    // 用途: 包含所有查询参数，如搜索条件、分页信息和认证token
    //toString() 是 URLSearchParams 对象的方法
    // 作用: 将 URLSearchParams 对象转换为 URL 查询字符串格式
}


export  default request;