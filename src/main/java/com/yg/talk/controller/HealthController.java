package com.yg.talk.controller;

import com.yg.talk.common.BaseResponse;
import com.yg.talk.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/health")
public class HealthController {

    @GetMapping(value = "/")
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success("OK");
    }
}
