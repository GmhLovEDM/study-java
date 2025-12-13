package com.itheima.service;

import com.itheima.domain.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    /** 根据用户 id 查询用户 */
    User findById(Integer id);

    /** 根据 用户名 查询用户 */
    User findByUserName(String username);

    /** 注册 */
    User register(String username, String password);
}
