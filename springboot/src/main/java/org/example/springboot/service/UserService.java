package org.example.springboot.service;


import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.entity.Account;
import org.example.springboot.entity.User;
import org.example.springboot.exception.CustomException;
import org.example.springboot.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.example.springboot.utils.TokenUtils;
import org.example.springboot.common.ModuleEnum;
import org.example.springboot.common.RoleEnum;
import org.example.springboot.entity.Admin;
import org.example.springboot.common.Constants;

import java.util.List;


@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    public void add(User user) {
        String username = user.getUsername(); //账号
        User dbUser = userMapper.selectByUsername(username);
        String post = user.getPost(); //邮箱
        User dbUserPost = userMapper.selectByPost(post);
        if (dbUser != null) { //注册的账号已存在，无法注册
            throw new CustomException("500", "账号已存在");
        }
        if (dbUserPost != null) { //邮箱已存在，无法注册
            throw new CustomException("500", "邮箱已存在");
        }
        if (StrUtil.isBlank(user.getPassword())) {  //密码没有填写
            user.setPassword("123");    // 默认密码123
        }
        if (StrUtil.isBlank(user.getName())) {  //名字没有填写
            user.setName(user.getUsername());    // 默认名字
        }
        //一定要设置角色
        user.setRole("USER");  //员工角色
        userMapper.insert(user);
    }

    public void update(User user) {
        userMapper.updateById(user);
    }

    public void deleteById(Integer id) {
        userMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }

    public List<User> selectAll(User user) {
        List<User> list = userMapper.selectAll(user);
        return list;
    }

    public PageInfo<User> selectPage(User user, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<User> list = userMapper.selectAll(user);
        return PageInfo.of(list);
    }

    public User login(Account account) {
        String username = account.getUsername(); //账号
        User dbUser = userMapper.selectByUsername(username);
        if (dbUser == null) {  //没查询到任何用户
            throw new CustomException("500", "账号不存在");
        }
        String password = account.getPassword();
        if (!dbUser.getPassword().equals(password)) {  //用户输入的密码和数据库中的不匹配
            throw new CustomException("500", "账号或密码错误");
        }
        String tokenData = dbUser.getId() + "-" + RoleEnum.USER.name();
        String token = TokenUtils.createToken(tokenData, dbUser.getPassword());
        dbUser.setToken(token);
        return dbUser;
    }

    public void register(User user) {
        this.add(user);
    }

    public void updatePassword(Account account) {
        Integer id = account.getId();
        User user = this.selectById(id);
        if (!user.getPassword().equals(account.getPassword())) {// 判断前端传来的密码与数据库中存储的是否匹配
            throw new CustomException("500", "原密码错误");
        } else if (account.getNewPassword().equals(account.getPassword())) {
            throw new CustomException("500", "两次密码一致");
        }
        user.setPassword(account.getNewPassword());
        this.update(user);
    }

}
