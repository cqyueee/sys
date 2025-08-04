package org.example.springboot.controller;

import jakarta.annotation.Resource;
import org.example.springboot.common.Result;
import org.example.springboot.entity.Account;
import org.example.springboot.entity.User;
import org.example.springboot.exception.CustomException;
import org.example.springboot.service.AdminService;
import org.example.springboot.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebController {

    @Resource
    private UserService userService;
    @Resource
    private AdminService adminService;

    @GetMapping("/hello")
    public String hello(){
        return "Hello!";
    }

    // 登录接口
    @PostMapping("/login")
    public Result login(@RequestBody Account account){
        Account result = null;
        if("ADMIN".equals(account.getRole())) { //管理员登录
            result =  adminService.login(account);
        } else if ("USER".equals(account.getRole())){
            result =  userService.login(account);
        }else {
            throw new CustomException("500","非法输入");
        }
        return Result.success(result);
    }

    //  注册接口
    @PostMapping("/register")
    public Result register(@RequestBody User user){
        userService.register(user);
        return Result.success();
    }

    // 修改密码
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account){
        if("ADMIN".equals(account.getRole())) { //管理员登录
            adminService.updatePassword(account);
        } else if ("USER".equals(account.getRole())){
            userService.updatePassword(account);
        } else {
            throw new CustomException("500","非法输入");
        }
        return Result.success();
    }

}


