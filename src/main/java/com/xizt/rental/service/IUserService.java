package com.xizt.rental.service;

import com.xizt.rental.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author teacher_shi
 * @since 2025-08-19
 */
public interface IUserService extends IService<User> {

    User selectByUsername(String username);
    List<String> selectRoleName(int id);
}
