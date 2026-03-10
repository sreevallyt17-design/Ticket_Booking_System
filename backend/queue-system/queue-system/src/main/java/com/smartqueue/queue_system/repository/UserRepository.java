package com.smartqueue.queue_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smartqueue.queue_system.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}