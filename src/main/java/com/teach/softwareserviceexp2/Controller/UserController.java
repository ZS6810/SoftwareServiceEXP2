package com.teach.softwareserviceexp2.Controller;

import com.teach.softwareserviceexp2.Repository.UserRepository;
import com.teach.softwareserviceexp2.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // 获取当前容器的主机名，用于验证负载均衡
    private String getHostName() {
        return System.getenv("HOSTNAME") != null ? System.getenv("HOSTNAME") : "Unknown-Instance";
    }

    // 写接口：保存用户
    @PostMapping("/save")
    public String saveUser(@RequestBody User user) {
        userRepository.save(user);
        return "【实例 " + getHostName() + "】成功写入用户 ID: " + user.getUserId();
    }

    // 读接口：查询用户
    @GetMapping("/find/{id}")
    public String findUser(@PathVariable("id") Integer id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            return "【实例 " + getHostName() + "】查询到用户: " + user.get().getUsername();
        } else {
            return "【实例 " + getHostName() + "】未找到该用户";
        }
    }
}
