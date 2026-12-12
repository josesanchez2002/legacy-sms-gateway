package dev.josesanchez.smsgateway.legacy;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DbUtil {

    @Autowired
    private DataSource ds;

    private static DataSource DATASOURCE;

    @PostConstruct
    public void init() {
        DATASOURCE = ds;
    }

    public static Connection getConnection() throws SQLException {
        return DATASOURCE.getConnection();
    }
}
