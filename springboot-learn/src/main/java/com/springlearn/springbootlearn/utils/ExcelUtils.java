package com.springlearn.springbootlearn.utils;


import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

public class ExcelUtils {
    public static void export(HttpServletResponse response, List list, String filename) {
        try {
            ExcelWriter writer = ExcelUtil.getWriter();//创建Excel写入器实例
            writer.write(list, true);//将数据列表写入Excel
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(filename, "UTF-8") + ".xlsx");
            ServletOutputStream os = response.getOutputStream();//用于将Excel数据写入HTTP响应中，供客户端下载
            //getOutputStream 是 HttpServletResponse 接口中的一个方法
            writer.flush(os, true);
            //作用: 将Excel写入器缓冲区的数据刷新到输出流
            //参数: true表示同时关闭写入器
            //用途: 确保Excel数据完整输出到响应流中
            writer.close();
            //作用: 关闭Excel写入器
            IoUtil.close(os);
            //关闭Servlet输出流
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}