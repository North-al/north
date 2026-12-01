package com.north.controller;

import com.north.system.result.Result;
import com.north.system.service.SysRoleService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/system/role")
public class SysRoleController {

    private SysRoleService sysRoleService;


    @PutMapping("/{roleId}/menus")
    public Result<Integer> updateRoleMenus(
            @PathVariable Long roleId,
            @RequestBody List<Long> menuIds) {
        return Result.success(sysRoleService.updateRoleMenus(roleId, menuIds));
    }
}
