package com.ivribin.demo.dao.jdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;


@Component
public class DbTableJdbc {
    private Logger logger = LoggerFactory.getLogger(DbTableJdbc.class);
    @Autowired
    JdbcTemplate jdbcTemplate;

    public void Update(){
        try{
            jdbcTemplate.update("INSERT INTO dbtable (name) VALUES ('puk')");
        }catch (Exception updateEx){
            System.out.println(updateEx);
            logger.info("DbTableJdbc.Update -> ERROR: " + updateEx);
        }
    }

}
