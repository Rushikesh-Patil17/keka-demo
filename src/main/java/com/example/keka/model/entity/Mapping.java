package com.example.keka.model.entity;

import java.util.HashMap;
import java.util.Map;

public class Mapping {

    private final Map<String, String> map = new HashMap<>();

    Mapping() {
        this.map.put("svc-payments", "+919900112233");
        this.map.put("svc-checkout", "+919900445566");
        this.map.put("svc-search", "+919900778899");
    }
}
