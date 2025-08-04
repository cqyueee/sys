package org.example.springboot.service;


import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.entity.Account;
import org.example.springboot.entity.Admin;
import org.example.springboot.exception.CustomException;
import org.example.springboot.mapper.AdminMapper;
import org.springframework.stereotype.Service;
import org.example.springboot.utils.TokenUtils;
import org.example.springboot.common.ModuleEnum;
import org.example.springboot.common.RoleEnum;

import java.util.List;

@Service
public class AdminService {

    @Resource
    private AdminMapper adminMapper;

    public void add(Admin admin) {
        String username = admin.getUsername(); //账号
        Admin dbAdmin = adminMapper.selectByUsername(username);
        if (dbAdmin != null) { //注册的账号已存在，无法新增
            throw new CustomException("500", "账号已存在");
        }
        if (StrUtil.isBlank(admin.getPassword())){  //密码没有填写
            admin.setPassword("admin");    // 默认密码admin
        }
        if (StrUtil.isBlank(admin.getName())){  //名字没有填写
            admin.setName(admin.getUsername());    // 默认名字
        }
        //一定要设置角色
        admin.setRole("ADMIN");  //管理员角色
        adminMapper.insert(admin);
    }

    public void update(Admin admin) {
        adminMapper.updateById(admin);
    }

    public void deleteById(Integer id) {
        adminMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for(Integer id : ids){
            this.deleteById(id);
        }
    }

    public Admin selectById(Integer id) {
        return adminMapper.selectById(id);
    }

    public List<Admin> selectAll(Admin admin) {
        List<Admin> list = adminMapper.selectAll(admin);
        return list;
    }
    public PageInfo<Admin> selectPage(Admin admin,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<Admin> list = adminMapper.selectAll(admin);
        return PageInfo.of(list);
    }

    public Admin login(Account account) {
        String username = account.getUsername(); //账号
        Admin dbAdmin =  adminMapper.selectByUsername(username);
        if (dbAdmin == null){  //没查询到任何用户
            throw new CustomException("500","账号不存在");
        }
        String password = account.getPassword();
        if (!dbAdmin.getPassword().equals(password)){  //用户输入的密码和数据库中的不匹配
            throw new CustomException("500","账号或密码错误");
        }
        String tokenData = dbAdmin.getId() + "-" + RoleEnum.ADMIN.name();
        String token = TokenUtils.createToken(tokenData, dbAdmin.getPassword());
        dbAdmin.setToken(token);
        return dbAdmin;
    }

    public void updatePassword(Account account) {
        Integer id = account.getId();
        Admin admin = this.selectById(id);
        if(!admin.getPassword().equals(account.getPassword())){// 判断前端传来的密码与数据库中存储的是否匹配
             throw new CustomException("500","原密码错误");
        } else if(account.getNewPassword().equals(account.getPassword()))  {
             throw new CustomException("500","两次密码一致");
        }
        admin.setPassword(account.getNewPassword());
        this.update(admin);
    }
}
