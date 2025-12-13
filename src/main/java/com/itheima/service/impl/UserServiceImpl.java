package com.itheima.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itheima.domain.User;
import com.itheima.exception.BizException;
import com.itheima.mapper.UserMapper;
import com.itheima.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User findById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public User findByUserName(String username) {
        return userMapper.selectOne(
                new LambdaQueryWrapper<User>()
                        .eq(User::getUsername, username)
        );
    }

    @Override
    public User register(String username, String password) {
        // 判断用户名是否存在
        User exist = findByUserName(username);
        if (exist != null) throw new BizException("用户名已存在");

        // 创建用户
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        // 插入数据库
        userMapper.insert(user);

        // 返回用户数据
        return userMapper.selectById(user.getId());
    }
}
