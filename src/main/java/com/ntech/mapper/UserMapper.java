package com.ntech.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ntech.model.UserModel;

@Mapper
public interface UserMapper {
    List<UserModel> findByCondition(UserModel condition);
}
