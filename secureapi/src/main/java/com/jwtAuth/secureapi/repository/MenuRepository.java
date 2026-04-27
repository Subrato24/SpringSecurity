package com.jwtAuth.secureapi.repository;

import com.jwtAuth.secureapi.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu,Integer> {
}
