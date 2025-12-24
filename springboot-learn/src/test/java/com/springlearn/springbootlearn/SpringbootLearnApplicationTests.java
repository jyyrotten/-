package com.springlearn.springbootlearn;

import com.springlearn.springbootlearn.entity.SysUser;
import com.springlearn.springbootlearn.mapper.SysUserMapper;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

// 修改这里：将 @MapperStay 改为 @MapperScan
@MapperScan("com.springlearn.springbootlearn.mapper")
@SpringBootTest
class SpringbootLearnApplicationTests {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Test
    void testFindAll() {
        List<SysUser> list = sysUserMapper.selectList(null);
        list.forEach(item -> {
            System.out.println(item.getUserId() + "\t" + item.getUsername());
        });
    }

    @Test
    void testFindById() {
        SysUser sysUser = sysUserMapper.selectById(1);
        System.out.println(sysUser);
    }

    @Test
    void testDeleteById() {
        int result = sysUserMapper.deleteById(5);
        System.out.println(result);
    }

   @Test
void testAdd() {
    SysUser sysUser = new SysUser();
    // 使用时间戳或UUID生成唯一用户名
    sysUser.setUsername("用户_" + System.currentTimeMillis());
    sysUser.setPassword("125456");
    sysUser.setNickname("普通用户");
    int result = sysUserMapper.insert(sysUser);
    System.out.println(result);
}

}
