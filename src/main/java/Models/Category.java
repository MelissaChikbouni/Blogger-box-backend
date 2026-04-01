package Models;

import java.util.UUID;
import java.util.List;
import java.util.ArrayList;


public class Category {

    private UUID id;

    private String name;

    public Category(UUID id, String name) {
        this.id = id;
        this.name = name;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
