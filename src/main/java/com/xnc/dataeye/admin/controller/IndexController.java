package com.xnc.dataeye.admin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-27 17:22:36
 */
@RestController
public class IndexController {
    @GetMapping("/index")
    public String index() {
        return "index.html";
    }
}
