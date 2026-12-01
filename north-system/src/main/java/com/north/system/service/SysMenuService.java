package com.north.system.service;

import com.north.system.domain.SysMenu;
import com.north.system.vo.RouterVo;

import java.util.List;

public interface SysMenuService {

    List<SysMenu> selectMenuTreeByUserId(Long userId);

    List<RouterVo> buildMenus(List<SysMenu> menus);

    List<SysMenu> selectMenuList(SysMenu menu, Long userId);

    SysMenu selectMenuById(Long menuId);

    List<SysMenu> buildMenuTreeSelect(List<SysMenu> menus);

    int insertMenu(SysMenu menu);

    int updateMenu(SysMenu menu);

    int deleteMenuById(Long menuId);

    List<Long> selectMenuIdsByRoleId(Long roleId);
}
