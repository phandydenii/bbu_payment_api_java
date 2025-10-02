package com.bbu.bbu_payment_api.Configure;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;


@Configuration
public class DataSourceConfig {
    private final Environment env;

    public DataSourceConfig(Environment env) {
        this.env = env;
    }

    @Bean
    public DataSource dataSource() {
        Map<Object, Object> targetDataSources = new HashMap<>();

        DriverManagerDataSource pp = new DriverManagerDataSource();
        pp.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        pp.setUrl(env.getProperty("spring.datasource.pp.url"));
        pp.setUsername(env.getProperty("spring.datasource.pp.username"));
        pp.setPassword(env.getProperty("spring.datasource.pp.password"));
        targetDataSources.put(
                "pp",
                pp
        );

//        DriverManagerDataSource tk = new DriverManagerDataSource();
//        tk.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        tk.setUrl(env.getProperty("spring.datasource.tk.url"));
//        tk.setUsername(env.getProperty("spring.datasource.tk.username"));
//        tk.setPassword(env.getProperty("spring.datasource.tk.password"));
//        targetDataSources.put(
//                "tk",
//                tk
//        );

//        DriverManagerDataSource campus2 = new DriverManagerDataSource();
//        campus2.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus2.setUrl(env.getProperty("campus.datasources.campus2.url"));
//        campus2.setUsername(env.getProperty("campus.datasources.campus2.username"));
//        campus2.setPassword(env.getProperty("campus.datasources.campus2.password"));
//        targetDataSources.put("campus2", campus2);
//
//        DriverManagerDataSource campus3 = new DriverManagerDataSource();
//        campus3.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus3.setUrl(env.getProperty("campus.datasources.campus3.url"));
//        campus3.setUsername(env.getProperty("campus.datasources.campus3.username"));
//        campus3.setPassword(env.getProperty("campus.datasources.campus3.password"));
//        targetDataSources.put("campus3", campus3);
//
//        DriverManagerDataSource campus4 = new DriverManagerDataSource();
//        campus4.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus4.setUrl(env.getProperty("campus.datasources.campus4.url"));
//        campus4.setUsername(env.getProperty("campus.datasources.campus4.username"));
//        campus4.setPassword(env.getProperty("campus.datasources.campus4.password"));
//        targetDataSources.put("campus4", campus4);
//
//        DriverManagerDataSource campus5 = new DriverManagerDataSource();
//        campus5.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus5.setUrl(env.getProperty("campus.datasources.campus5.url"));
//        campus5.setUsername(env.getProperty("campus.datasources.campus5.username"));
//        campus5.setPassword(env.getProperty("campus.datasources.campus5.password"));
//        targetDataSources.put("campus5", campus5);
//
//        DriverManagerDataSource campus6 = new DriverManagerDataSource();
//        campus6.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus6.setUrl(env.getProperty("campus.datasources.campus6.url"));
//        campus6.setUsername(env.getProperty("campus.datasources.campus6.username"));
//        campus6.setPassword(env.getProperty("campus.datasources.campus6.password"));
//        targetDataSources.put("campus6", campus6);
//
//        DriverManagerDataSource campus7 = new DriverManagerDataSource();
//        campus7.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus7.setUrl(env.getProperty("campus.datasources.campus7.url"));
//        campus7.setUsername(env.getProperty("campus.datasources.campus7.username"));
//        campus7.setPassword(env.getProperty("campus.datasources.campus7.password"));
//        targetDataSources.put("campus7", campus7);
//
//        DriverManagerDataSource campus8 = new DriverManagerDataSource();
//        campus8.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus8.setUrl(env.getProperty("campus.datasources.campus8.url"));
//        campus8.setUsername(env.getProperty("campus.datasources.campus8.username"));
//        campus8.setPassword(env.getProperty("campus.datasources.campus8.password"));
//        targetDataSources.put("campus8", campus8);
//
//        DriverManagerDataSource campus9 = new DriverManagerDataSource();
//        campus9.setDriverClassName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//        campus9.setUrl(env.getProperty("campus.datasources.campus9.url"));
//        campus9.setUsername(env.getProperty("campus.datasources.campus9.username"));
//        campus9.setPassword(env.getProperty("campus.datasources.campus9.password"));
//        targetDataSources.put("campus9", campus9);

        CampusRoutingDataSource routingDataSource = new CampusRoutingDataSource();
        routingDataSource.setTargetDataSources(targetDataSources);
        routingDataSource.setDefaultTargetDataSource(targetDataSources.get("pp"));

        return routingDataSource;
    }
}