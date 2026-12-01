package com.north.system.service.impl;

import com.north.system.mapper.SysRoleMapper;
import com.north.system.mapper.SysRoleMenuMapper;
import com.north.system.service.SysRoleService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class SysRoleServiceImpl implements SysRoleService {

    private final SysRoleMapper sysRoleMapper;
    private final SysRoleMenuMapper sysRoleMenuMapper;


    @Override
    public List<String> selectRoleKeysByUserId(Long userId) {
        return sysRoleMapper.selectRoleKeysByUserId(userId);
    }

    @Override
    @Transactional
    public int updateRoleMenus(Long roleId, List<Long> menuIds) {
        if (roleId == null || roleId <= 0) {
            throw new IllegalArgumentException("角色ID不合法");
        }

        sysRoleMenuMapper.deleteRoleMenusByRoleId(roleId);

        if (menuIds == null || menuIds.isEmpty()) {
            return 0;
        }

        List<Long> validMenuIds = menuIds == null
                ? new ArrayList<>()
                : menuIds.stream()
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        return sysRoleMenuMapper.batchInsertRoleMenus(roleId, validMenuIds);
    }
}
