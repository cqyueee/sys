package org.example.springboot.controller;

import cn.hutool.core.io.FileUtil;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.example.springboot.common.Result;
import org.example.springboot.exception.CustomException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/*
专门用来处理文件上传，文件相关的接口
 */
@RestController
@RequestMapping("/files")
public class FileController {

    //System.getProperty("user.dir") 获取到当前项目的根路径
    private static final String filePath = System.getProperty("user.dir")  +  "/files/";

    //文件上传接口
   @PostMapping("/upload")
    public Result upload(MultipartFile file){   //文件流的形式接受前端发送过来的文件
       String originalFilename = file.getOriginalFilename();  // xxx.png
       if (FileUtil.isDirectory(filePath)){  //如果目录不存在，需要先创建目录
           FileUtil.mkdir(filePath);  //创建一个files目录
       }
       // 提供文件存储的完整路径
       // 给文件名加一个唯一标识 时间戳
       String fileName = System.currentTimeMillis() + "_" + originalFilename;
       String realPath = filePath +fileName; // 完整的文件路径
       try {
           FileUtil.writeBytes(file.getBytes(),realPath);
       } catch (IOException e) {
           e.printStackTrace();
           throw new CustomException("500","文件上传失败");
       }
       //返回一个网络路径 http://localhost:8080/files/download/xxx.jpg
       String url = "http://localhost:8080/files/download/" + fileName;
       return Result.success(url);
   }

   //读取接口
   @GetMapping("/download/{fileName}")
    public void download(@PathVariable String fileName, HttpServletResponse response){
       try {
           response.addHeader("Content-Disposition","attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
           response.setContentType("application/octet-stream");
           ServletOutputStream os = response.getOutputStream();
           String realPath = filePath +fileName; // 完整的文件路径
           // 获取文件字节数组
           byte[] bytes = FileUtil.readBytes(realPath);
           os.write(bytes);
           os.flush();
           os.close();
       } catch (IOException e) {
           e.printStackTrace();
           throw new CustomException("500","文件下载失败");
       }
   }
}
