package com.ntech.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ntech.dto.req.UserRequestDto;
import com.ntech.dto.res.UserResponseDto;
import com.ntech.mapper.UserMapper;
import com.ntech.model.UserModel;

/**
 * ユーザ取得サービス
 */
@Service
public class UserService {
    private final UserMapper mapper;

    /**
     * コンストラクタ
     * @param mapper
     */
    public UserService(UserMapper mapper) {
        this.mapper = mapper;
    }

    /**
     * ユーザ情報取得
     * @param request
     * @return
     */
    public List<UserResponseDto> authenticate(UserRequestDto request) {

        UserModel condition = new UserModel();

        // リクエスト DTO のフィールド名と Model の対応に注意
        if (request.getId() != null) condition.setId(request.getId());
        if (request.getName() != null) condition.setName(request.getName());
        if (request.getEmail() != null) condition.setEmail(request.getEmail());

        // Mapper経由でDBアクセス
        List<UserModel> users = mapper.findByCondition(condition);

        // responseは早めに取得
        List<UserResponseDto> response = new ArrayList<>();

        // 1件もない場合は200 OK メッセージ送信
        if (users.isEmpty()) {
            UserResponseDto dto = new UserResponseDto();
            dto.setMessage("ユーザが存在しません");
            response.add(dto);
            return response;
        }
        
        // Model->DTOに詰め替え
        users.forEach(user -> {
            UserResponseDto dto = new UserResponseDto();
            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setPassword(user.getPassword());
            response.add(dto);
        });

        // 認証成功メッセージを返す
        return response;
    }
}
