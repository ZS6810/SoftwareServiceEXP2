package com.teach.softwareserviceexp2.Repository;

import com.teach.softwareserviceexp2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // JpaRepository 默认已经自带了 save() 和 findById() 方法
}
