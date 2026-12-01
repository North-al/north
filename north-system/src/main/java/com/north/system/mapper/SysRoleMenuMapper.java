package com.north.system.mapper;

import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SysRoleMenuMapper {
    int deleteRoleMenusByRoleId(Long roleId);

    int batchInsertRoleMenus(
            @Param("roleId") Long roleId,
            @Param("menuIds") List<Long> menuIds);
}
