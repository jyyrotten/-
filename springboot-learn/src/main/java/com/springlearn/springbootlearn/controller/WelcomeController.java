package com.springlearn.springbootlearn.controller;

import com.springlearn.springbootlearn.common.CustomException;
import com.springlearn.springbootlearn.common.Result;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.HashMap;
import java.util.Map;
@Controller
@RequestMapping("/welcome")
public class WelcomeController {
    @RequestMapping("/index")
    @ResponseBody
    public Result index(){
        System.out.println("欢迎访问index控制器");
        if(2>1){
            throw new CustomException(500,"账号已冻结");
        }
        return Result.success("hello");
    }
    @RequestMapping("/list")
    @ResponseBody
    public Result list(){
        Map<String,Object>map=new HashMap<>();
        map.put("name","张三");
        map.put("phone","15877447563");
        return Result.success(map);
    }
}
