package model;

import java.util.Objects;

public class Goods {

    private int id;
    private String name;
    private String unit;
    private String description;

    public Goods() {
    }

    public Goods(int id, String name, String unit, String description) {
        this.id = id;
        this.name = name;
        this.unit = unit;
        this.description = description;
    }

    public Goods(String name, String unit, String description) {
        this.name = name;
        this.unit = unit;
        this.description = description;
    }

    // getters & setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Goods)) return false;
        Goods other = (Goods) obj;
        return this.id == other.id;
    }
}
