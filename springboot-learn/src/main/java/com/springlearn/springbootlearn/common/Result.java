package com.springlearn.springbootlearn.common;
import java.io.Serializable;
import lombok.Data;
@Data
//统一响应格式
//Serializable允许对象转换为字节流进行存储或传输，将对象保存到文件或数据库
public class Result implements Serializable{
    private  Integer code;//Integer 是 int 基本数据类型的包装类
    private String message;
    private Object data;//Java 中所有类的根父类，可以承载任意类型的数据
    private Long timestamp;//Long 是 long 基本数据类型的包装类
    public Result() {
        this.timestamp = System.currentTimeMillis();
    }
    public static Result success(Object data) {
        //Object 是 Java 中所有类的根父类，因此可以接受任何类型的对象作为参数
        Result result = new Result();
        result.setCode(200);
        result.setMessage("操作成功");
        result.setData(data);
        return result;
    }
    public static Result success(){
     return success(null);
    }
    public static Result error(String message) {
        Result result = new Result();
        result.setCode(500);
        result.setMessage(message);
        result.setData(null);
        return result;
    }
    public static Result error(Integer code, String message) {
        Result result = new Result();
        result.setCode(code);
        result.setMessage(message);
        result.setData(null);
        return result;
    }

}
