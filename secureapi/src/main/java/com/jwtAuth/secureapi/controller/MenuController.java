package com.jwtAuth.secureapi.controller;

import com.jwtAuth.secureapi.entity.Menu;
import com.jwtAuth.secureapi.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MenuController {

    @Autowired
    MenuService menuService;

    @GetMapping("/menu")
    public List<Menu> getAllMenu(){
        return menuService.getMenu();
    }

    @PostMapping("/addItem")
    public String addInMenu(@RequestBody Menu menu){
        return menuService.addMenu(menu);
    }

}
