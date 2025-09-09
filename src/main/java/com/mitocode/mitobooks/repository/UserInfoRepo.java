package com.mitocode.mitobooks.repository;

import com.mitocode.mitobooks.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserInfoRepo extends JpaRepository<UserInfo,Integer> {

    UserInfo findByUsername(String username);
}
