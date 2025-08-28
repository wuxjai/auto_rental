package com.xizt.rental.controller;

import com.xizt.rental.entity.User;
import com.xizt.rental.service.IUserService;
import com.xizt.rental.util.Result;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author teacher_shi
 * @since 2025-08-19
 */
@RestController
@RequestMapping("/rental/user")
public class UserController {
    @Resource
    private IUserService userService;

    @GetMapping
    public Result<List<User>> getUsers() {
        return Result.success(userService.list());
    }
}
