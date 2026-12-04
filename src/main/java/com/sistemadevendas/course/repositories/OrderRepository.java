package com.sistemadevendas.course.repositories;

import com.sistemadevendas.course.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository <Order, Long> {



}
