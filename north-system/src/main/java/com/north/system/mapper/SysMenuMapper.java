package com.north.system.mapper;

import com.north.system.domain.SysMenu;

import java.util.List;

public interface SysMenuMapper {
    List<SysMenu> selectMenuTreeByUserId(Long userId);

    List<SysMenu> selectMenuList(SysMenu menu);

    SysMenu selectMenuById(Long menuId);

    List<SysMenu> selectMenuListByUserId(Long userId);

    int insertMenu(SysMenu menu);

    int updateMenu(SysMenu menu);

    int deleteMenuById(Long menuId);

    int countMenuByParentId(Long menuId);

    int countRoleMenuByMenuId(Long menuId);

    List<Long> selectMenuIdsByRoleId(Long roleId);
}
