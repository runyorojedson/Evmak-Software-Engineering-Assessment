package com.evmak.parking.repository;

import com.evmak.parking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // tells Spring Boot this is a repository bean
public interface UserRepository extends JpaRepository<User, Long> {
}
