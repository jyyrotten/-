package com.springlearn.springbootlearn.controller;


import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.springlearn.springbootlearn.common.CustomException;
import com.springlearn.springbootlearn.common.Result;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.net.URLEncoder;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
public class FileController {
    @Value("${file.upload.path}")//注入文件上传路径配置
    private  String uploadPath;
    @Value("${file.download.path}")//注入文件下载路径配置
    private String downloadPath;

    @PostMapping("/upload")
    public Result uploadFile(HttpServletRequest request, @RequestParam("file")MultipartFile file) throws  Exception{
        //获取上传文件的后缀名  来源: cn.hutool.core.io.FileUtil
        //在文件上传场景中，将 multipart/form-data 请求中的文件部分绑定到 MultipartFile 对象
        String ext= FileUtil.extName(file.getOriginalFilename());

        //判断服务器上是否存在上传的目录，如果不存在则创建
        File dir=new File(uploadPath);
        if(dir.exists()== false){
            dir.mkdirs();//创建上传目录
        }

        //生成唯一的名称：随机算法或时间戳，UUID的方法
        // toString()将 UUID 对象转换为其字符串形式的表示
        String filename= UUID.randomUUID().toString();

        //保存文件
        File dest=new File(uploadPath+filename+"."+ext);
        file.transferTo( dest);
        //transferTo( dest)将上传的文件内容传输并保存到指定的目标文件位置
        //返回客户端上传文件的访问地址
        String url = StrUtil.removeSuffix(request.getRequestURL(),"/upload") + "/api/" + filename +"."+ ext;
        //StrUtil.removeSuffix():移除字符串末尾指定的后缀
        //ext  FileUtil.extName(file.getOriginalFilename())，作用: 保留原始文件的扩展名
        return Result.success(url);

    }

//富文本编辑器文件上传接口
    @PostMapping("/wang/upload")
    public Map<String, Object> uploadWangEditorFile(HttpServletRequest request, @RequestParam("file") MultipartFile file) throws Exception {
        // 获取文件的后缀名（类型）
        String ext = FileUtil.extName(file.getOriginalFilename());

        // 创建文件存储目录
        File dir = new File(uploadPath);
        if (dir.exists() == false) {
            dir.mkdirs();
        }
        // 生成唯一标识码（文件名）
        String uuid = UUID.randomUUID().toString();
        // 保存文件
        File dest = new File(uploadPath + uuid + "." + ext);
        file.transferTo(dest);
        // 构造访问 URL
        String url = StrUtil.removeSuffix(request.getRequestURL(), "/wang/upload") + "/api/" + uuid + "." + ext;

        Map<String, Object> map = new HashMap<>();
        map.put("errno", 0);
        Map<String, Object> data = new HashMap<>();
        data.put("url", url);
        map.put("data", data);

        return map;
    }


    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String filename) throws Exception {
        // 获取文件路径
        //PathVariable String filename:来源: Spring框架注解，作用: 从URL路径中提取文件名参数，绑定到方法参数上
        Path path = Paths.get(downloadPath).resolve(filename).normalize();
        //downloadPath: 从配置文件注入的下载路径
        //resolve(filename): 将文件名解析到基础路径中
        //normalize(): 规范化路径，消除.和..等冗余元素
        Resource resource = new UrlResource(path.toUri());
//将文件路径包装为Spring资源对象，便于HTTP响应处理
        if (resource.exists() && resource.isReadable()) {
            return ResponseEntity.ok()//构建HTTP 200成功响应
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)//设置响应内容类型为二进制流，适用于任意文件下载
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=" + URLEncoder.encode(resource.getFilename(), "utf-8"))
                    //设置Content-Disposition头部，指示浏览器以附件形式下载文件
                    .body(resource);//设置响应体为文件资源内容
        } else {
            throw new CustomException(404,"文件不存在！");
        }
    }

}
