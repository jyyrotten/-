package com.springlearn.springbootlearn.controller;

import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.entity.SysUser;
import com.springlearn.springbootlearn.service.SysUserService;
import com.springlearn.springbootlearn.utils.ExcelUtils;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.service.annotation.PutExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.util.Arrays;
import java.util.List;


@RestController
@RequestMapping("/sysUser")
    public class SysUserController {
    @Autowired
    private SysUserService sysUserService;
//要先在终端启动项目，再到网站输入地址才能访问接口
    //查询的AIP接口
  @GetMapping("/list")
    public Result list(){  // 将返回类型从 String 改为 Result
    List<SysUser> list = sysUserService.list();
    return Result.success(list);  // 直接返回 Result 对象
}
//多条件查询的API接口
@GetMapping("/list02")
    public Result list02(SysUser sysUser){
      //处理三个查询条件：用户名 昵称 类型
    QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();

    //模糊查询 用户名，昵称
    queryWrapper.like(StringUtils.hasText(sysUser.getUsername()),"username",sysUser.getUsername());
    queryWrapper.like(StringUtils.hasText(sysUser.getNickname()),"nickname",sysUser.getNickname());

    //精确查询
    queryWrapper.eq(StringUtils.hasText(sysUser.getType()),"type",sysUser.getType());

    //分页处理
        Page<SysUser> page = new Page<>(sysUser.getPageNum(), sysUser.getPageSize());

        List<SysUser> list = sysUserService.page(page, queryWrapper).getRecords();
        Map<String,Object> map = new HashMap<>();
        map.put("total", page.getTotal());
        map.put("list", list);
    return Result.success(map);  // 直接返回 Result 对象
}



//添加的API接口
@PostMapping
    public Result save(@RequestBody  SysUser sysUser){
    sysUserService.save(sysUser);
    return Result.success();
}
//用RequestBody接收post\get请求，"/{id}"路径变量
@RequestMapping("/{id}")
    public Result findOne(@PathVariable("id") Integer id){
    SysUser sysUser = sysUserService.getById(id);
    return Result.success(sysUser);//返回前端的数据
}
    @PutMapping
    public Result update(@RequestBody SysUser sysUser){
        sysUserService.updateById(sysUser);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer[] id){
        sysUserService.removeByIds(Arrays.asList(id));
        return Result.success();
    }
    @GetMapping("/export")
    public void exportData(HttpServletResponse response, SysUser sysUser) throws Exception {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        // 模糊查询 用户名
        queryWrapper.like(StringUtils.hasText(sysUser.getUsername()), "username", sysUser.getUsername());
        //hasText空值检查: 判断字符串是否为 null；空白检查: 判断字符串是否为空字符串 "" 或只包含空白字符
        // 模糊查询 昵称
        queryWrapper.like(StringUtils.hasText(sysUser.getNickname()), "nickname", sysUser.getNickname());
        // 精确查询 类型
        queryWrapper.eq(StringUtils.hasText(sysUser.getType()), "type", sysUser.getType());
        // 查询所有的用户信息
        List<SysUser> list = sysUserService.list(queryWrapper);

        ExcelUtils.export(response, list, "用户信息");//将查询到的用户数据导出为Excel文件并返回给前端

       /* // 调用Hutool工具方法导出数据到excel
        ExcelWriter writer = ExcelUtil.getWriter();
        writer.write(list, true);

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment;filename=test.xlsx");

        OutputStream os = response.getOutputStream();
        writer.flush(os, true);
        writer.close();
        IoUtil.close(os);*/
    }
@PostMapping("/import")
    public Result importData(@RequestParam("file") MultipartFile file) throws Exception{
      ExcelReader reader = ExcelUtil.getReader(file.getInputStream());//使用Hutool工具创建Excel读取器
      List<SysUser> list = reader.readAll(SysUser.class);//将Excel数据解析为SysUser对象列表；功能: 自动映射Excel列到SysUser实体类字段
      //SysUser.class告诉 ExcelReader 将Excel数据映射到 SysUser 实体类
    int count =0;
      for(SysUser sysUser : list){
          //sysUser循环变量: 用于遍历 list 集合中的每一个 SysUser 对象；数据载体: 临时存储从 Excel 文件中读取并转换成的每个用户数据对象
          sysUserService.save(sysUser);
          count++;
      }
      return Result.success("成功导入"+count+"条数据");
}


}
