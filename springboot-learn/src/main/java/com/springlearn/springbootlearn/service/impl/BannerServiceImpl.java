package com.springlearn.springbootlearn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.springlearn.springbootlearn.entity.Banner;
import com.springlearn.springbootlearn.mapper.BannerMapper;
import com.springlearn.springbootlearn.service.BannerService;
import org.springframework.stereotype.Service;

@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {
}
