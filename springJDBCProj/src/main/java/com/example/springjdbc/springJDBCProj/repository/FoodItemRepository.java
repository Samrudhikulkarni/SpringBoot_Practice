package com.example.springjdbc.springJDBCProj.repository;


import com.example.springjdbc.springJDBCProj.model.FoodItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class FoodItemRepository {

    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(FoodItem fd){

        String sql="insert into foodItem (fid,fname,ftype) values (?,?,?)";
        jdbc.update(sql,fd.getFoodItemId(),fd.getFoodItemName(),fd.getType());

        System.out.println("Food Item saved...");
    }

    public List<FoodItem> findAll(){
        String sql="select * from foodItem";

        //RowMapper tells Spring how to turn one row of a database result into one Java object.
        //It is interface having mapRow method
        RowMapper<FoodItem> mapper=new RowMapper<FoodItem>() {
            @Override
            public FoodItem mapRow(ResultSet rs, int rowNum) throws SQLException {
                FoodItem fd=new FoodItem();
                fd.setFoodItemId(rs.getInt("fid"));
                fd.setFoodItemName(rs.getString("fname"));
                fd.setType(rs.getString("ftype"));
                return fd;
            }
        };
        return jdbc.query(sql,mapper);
    }

}
