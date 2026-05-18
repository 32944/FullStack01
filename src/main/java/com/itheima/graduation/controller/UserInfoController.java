package com.itheima.graduation.controller;

import com.itheima.graduation.service.SysUserService;
import com.itheima.graduation.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserInfoController {

    @Autowired
    private SysUserService sysUserService;

    @PostMapping("/updateTargetJob")
    public Result<Void> updateTargetJob(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        String targetJob = (String) params.get("targetJob");
        
        sysUserService.updateTargetJob(id, targetJob);
        return Result.success();
    }
}
