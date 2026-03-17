package com.mfenggg.deepseek.controller;

import com.mfenggg.deepseek.common.BaseResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/test")
@RestController
public class TestController {

    @RequestMapping("/a")
    private BaseResponse<String> Test(String prompt){
        return BaseResponse.success(prompt);
    }
}
