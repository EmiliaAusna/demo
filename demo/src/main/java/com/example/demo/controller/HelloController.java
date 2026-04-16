package com.example.demo.controller;

import com.example.demo.config.Userconfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @Value("${name}")
    private String name;
    @Value("${person.name}")
    private String personName;
    @Value("${address[0]}")
    private String address1;
    @Value("${msg1}")
    private String msg1;
    @Autowired
    private Environment env;
    @Autowired
    private Userconfig person;
    @RequestMapping("/hello2")
    public String hello2(){
        System.out.println("顶级name:"+name);
        System.out.println("person对象name:"+personName);
        System.out.println("address数组对象:"+address1);
        System.out.println("msg:"+msg1);
        System.out.println("-----------------------------------");
        System.out.println("Autowired自动匹配单个注入:"+env.getProperty("address1[0]"));
        System.out.println("实体批量绑定，输出："+person);
        return "hello "+ name +"!";
    }
    @RequestMapping("/hello")
    public String hello(){
        return "hello Spring Boot !";
    }
}
