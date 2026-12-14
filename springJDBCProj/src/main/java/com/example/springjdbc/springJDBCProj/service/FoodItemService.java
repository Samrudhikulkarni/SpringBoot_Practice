package com.example.springjdbc.springJDBCProj.service;

import com.example.springjdbc.springJDBCProj.model.FoodItem;
import com.example.springjdbc.springJDBCProj.repository.FoodItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodItemService {

    private FoodItemRepository fdr;

    public FoodItemRepository getFdr() {
        return fdr;
    }

    @Autowired
    public void setFdr(FoodItemRepository fdr) {
        this.fdr = fdr;
    }

    public void addFoodItem(FoodItem fi){
        fdr.save(fi);
    }

    public List<FoodItem> getAllFoodItem(){
        return fdr.findAll();
    }
}
