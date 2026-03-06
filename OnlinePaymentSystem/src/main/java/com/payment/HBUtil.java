package com.payment;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HBUtil {

    private static SessionFactory factory;

    static {

        Properties props = new Properties();

        props.put("hibernate.connection.driver_class","com.mysql.cj.jdbc.Driver");
        props.put("hibernate.connection.url","jdbc:mysql://localhost:3306/payment_db");
        props.put("hibernate.connection.username","root");
        props.put("hibernate.connection.password","Vishal@2004");

        props.put("hibernate.hbm2ddl.auto","update");
        props.put("hibernate.show_sql","true");

        Configuration cfg = new Configuration();

        cfg.setProperties(props);

        cfg.addAnnotatedClass(Payment.class);
        cfg.addAnnotatedClass(CreditCardPayment.class);
        cfg.addAnnotatedClass(UpiPayment.class);
        cfg.addAnnotatedClass(NetBankingPayment.class);

        factory = cfg.buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }
}