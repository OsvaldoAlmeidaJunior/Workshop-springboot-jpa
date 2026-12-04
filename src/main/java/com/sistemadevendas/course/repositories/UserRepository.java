package com.sistemadevendas.course.repositories;

import com.sistemadevendas.course.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UserRepository extends JpaRepository <User, Long> {



}
