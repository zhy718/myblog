package com.example.myblog.controller;
import com.example.myblog.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController

public class HealthController {
    @GetMapping("/health")
    public Result<String>health(){
        return Result.success("服务器运行正常");
    }
}
.
