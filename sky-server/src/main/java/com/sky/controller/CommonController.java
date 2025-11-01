package com.sky.controller;

import com.sky.constant.MessageConstant;
import com.sky.result.Result;
import com.sky.utils.AliOssUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 *通用接口
 * @Author 刘凯
 * @date 2025年10月04日21:59
 */
@RestController
@RequestMapping("/admin/common")
@Slf4j
@Api(tags = "通用接口")
public class CommonController {

//   阿里云OSS上传
    @Autowired
    private AliOssUtil aliOssUtil;
    /**
     * 文件上传
     * @param file
     * @return
     */
    @PostMapping("/upload")
    @ApiOperation("文件上传")
    public Result<String> upload(MultipartFile file) {
        log.info("文件上传{}",file);
        try {
            //原始文件名
            String originalFilename = file.getOriginalFilename();
//            截取原始文件名后缀
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
//            构建新文件名称
            String objectName = UUID.randomUUID().toString() + extension;
//            文件请求路径
            String filePath = aliOssUtil.upload(file.getBytes(), objectName);
            return Result.success(filePath);
        } catch (IOException e) {
            log.error("文件上传失败:{}",e.getMessage());
        }
        return Result.error(MessageConstant.UPLOAD_FAILED);
    }

//    @PostMapping("/upload")
//    @ApiOperation("文件上传")
//    public Result<String> upload(MultipartFile file) throws Exception {
//        log.info("文件上传{}",file);
////        获取初始文件名
//        String originalFilename = file.getOriginalFilename();
////        构造唯一文件名
//        int index = originalFilename.lastIndexOf(".");
//        String extname = originalFilename.substring(index);
//        String newFile = UUID.randomUUID().toString()+extname;
//        log.info("新闻文件名:{}",newFile);
//        file.transferTo(new File("E:\\CangqiongTakeout\\sky-take-out\\sky-server\\src\\main\\resources\\image\\"+newFile));
//        return Result.success("E:\\CangqiongTakeout\\sky-take-out\\sky-server\\src\\main\\resources\\image\\"+newFile);
//    }
}
