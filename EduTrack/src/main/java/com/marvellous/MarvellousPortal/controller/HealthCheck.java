package com.marvellous.MarvellousPortal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck
{
    @GetMapping("Test")
    public String HealthCheck()
    {
        return "Everything is OK";
    }

    @GetMapping("/hello")
    public String hello()
    {
        return "Hello";
}


}
