package com.springlearn.springbootlearn.controller;


import com.springlearn.springbootlearn.common.Result;
import com.springlearn.springbootlearn.service.BannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/banner")
public class BannerController {
    @Autowired
    private BannerService bannerService;

    @GetMapping("/all")
    public Result list(){
        return Result.success(bannerService.list());
    }
}
