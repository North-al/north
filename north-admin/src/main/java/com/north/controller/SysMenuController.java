package com.north.controller;


import com.north.common.core.domain.model.LoginUser;
import com.north.system.domain.SysMenu;
import com.north.system.result.Result;
import com.north.system.service.SysMenuService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/system/menu")
@AllArgsConstructor
public class SysMenuController {

    private final SysMenuService sysMenuService;

    @GetMapping("/list")
    public Result<List<SysMenu>> list(SysMenu menu,
                                      @AuthenticationPrincipal LoginUser loginUser) {
        List<SysMenu> menus =
                sysMenuService.selectMenuList(menu, loginUser.getUserId());

        return Result.success(menus);
    }

    @GetMapping("/{menuId}")
    public Result<SysMenu> getInfo(@PathVariable Long menuId) {
        return Result.success(sysMenuService.selectMenuById(menuId));
    }

    @GetMapping("/treeSelect")
    public Result<List<SysMenu>> treeSelect(
            SysMenu menu,
            @AuthenticationPrincipal LoginUser loginUser) {
        List<SysMenu> menus =
                sysMenuService.selectMenuList(menu, loginUser.getUserId());

        return Result.success(sysMenuService.buildMenuTreeSelect(menus));
    }

    @PostMapping
    public Result<Integer> add(@RequestBody @Valid SysMenu menu) {
        return Result.success(sysMenuService.insertMenu(menu));
    }

    @PutMapping
    public Result<Integer> edit(@RequestBody @Valid SysMenu menu) {
        return Result.success(sysMenuService.updateMenu(menu));
    }

    @DeleteMapping("/{menuId}")
    public Result<Integer> remove(@PathVariable Long menuId) {
        return Result.success(sysMenuService.deleteMenuById(menuId));
    }

    @GetMapping("/roleMenuTreeselect/{roleId}")
    public Result<Map<String, Object>> roleMenuTreeselect(
            @PathVariable Long roleId,
            @AuthenticationPrincipal LoginUser loginUser) {

        List<SysMenu> menus =
                sysMenuService.selectMenuList(
                        new SysMenu(),
                        loginUser.getUserId()
                );

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("checkedKeys",
                sysMenuService.selectMenuIdsByRoleId(roleId));
        data.put("menus",
                sysMenuService.buildMenuTreeSelect(menus));

        return Result.success(data);
    }
}