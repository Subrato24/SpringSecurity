package com.jwtAuth.secureapi.service;

import com.jwtAuth.secureapi.entity.Menu;
import com.jwtAuth.secureapi.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    @Autowired
    MenuRepository menuRepo;

    public List<Menu> getMenu(){
        return menuRepo.findAll();
    }

    public String addMenu(Menu menu){
        if(menuRepo.findById(menu.getId()).isPresent()){
            return "Item Already Present !!!";
        }

        menuRepo.save(menu);
        return "Item Added To List !!!";
    }
}
