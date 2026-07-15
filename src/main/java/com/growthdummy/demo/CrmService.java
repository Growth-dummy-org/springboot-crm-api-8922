package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CrmService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Crm> items = new ArrayList<>();
    private long seq = 0;

    public List<Crm> findAll() {
        return items;
    }

    public Crm create(String name) {
        Crm item = new Crm(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Crm item) {
        System.out.println("created crm " + item.getId());
    }
}
