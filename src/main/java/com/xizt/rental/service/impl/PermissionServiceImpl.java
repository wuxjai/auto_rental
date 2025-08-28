package com.xizt.rental.service.impl;

import com.xizt.rental.entity.Permission;
import com.xizt.rental.mapper.PermissionMapper;
import com.xizt.rental.service.IPermissionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author teacher_shi
 * @since 2025-08-19
 */
@Service
@Transactional
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements IPermissionService {

    @Override
    public List<Permission> selectPermissionListByUserId(Integer id) {
        return baseMapper.selectPermissionListByUserId(id);
    }
}
