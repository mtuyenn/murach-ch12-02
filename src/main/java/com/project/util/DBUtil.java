package com.project.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DBUtil {

    private static final EntityManagerFactory emf = createEmFactory();

    private static EntityManagerFactory createEmFactory() {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        // Chạy local -> dùng cấu hình trong persistence.xml
        if (url == null) {
            return Persistence.createEntityManagerFactory("emailListPU");
        }

        // Chạy trên Render -> lấy url, user, password từ biến môi trường
        Map<String, String> props = new HashMap<>();
        props.put("jakarta.persistence.jdbc.url", url);
        props.put("jakarta.persistence.jdbc.user", user);
        props.put("jakarta.persistence.jdbc.password", password);
        return Persistence.createEntityManagerFactory("emailListPU", props);
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
