package com.monish.user.service.repositories;

import com.monish.user.service.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepository extends JpaRepository <User, String> {

}
