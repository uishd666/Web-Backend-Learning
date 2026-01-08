package com.demo.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    /**
     * 基础GET接口
     * 访问地址：http://localhost:8080/api/demo/hello
     */
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Spring Boot! 这是您的第一个接口。";
    }

    /**
     * 带参数的GET接口
     * 访问地址：http://localhost:8080/api/demo/greet?name=张三
     */
    @GetMapping("/greet")
    public String greetUser(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "请输入您的名字";
        }
        return "您好，" + name + "！欢迎使用Spring Boot。";
    }

    /**
     * 返回JSON数据的接口
     * 访问地址：http://localhost:8080/api/demo/info
     */
    @GetMapping("/info")
    public ApiResponse getAppInfo() {
        ApiResponse response = new ApiResponse();
        response.setCode(200);
        response.setMessage("操作成功");
        response.setData("Spring Boot Demo API - 版本 1.0.0");
        return response;
    }

    /**
     * 内部类 - 统一的响应格式
     */
    public static class ApiResponse {
        private int code;
        private String message;
        private Object data;

        // Getter和Setter方法
        public int getCode() {
            return code;
        }

        public void setCode(int code) {
            this.code = code;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Object getData() {
            return data;
        }

        public void setData(Object data) {
            this.data = data;
        }
    }
}