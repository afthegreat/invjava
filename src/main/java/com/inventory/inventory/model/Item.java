package com.inventory.inventory.model;

import com.inventory.inventory.enums.ItemType;

import jakarta.persistence.*;

@Entity
@Table(name = "item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    @Enumerated(EnumType.STRING)
    private ItemType type;
    private Integer minatstock;
    private Integer reorderlevel;
    private String unitofmeasurement;
    private boolean isspecial = false;

    // getters and setters
    public Long getId() {
        return id;
    }

    public ItemType getType() {
        return type;
    }

    public void setType(ItemType type) {
        this.type = type;

        if (type == ItemType.fixed) {
            this.isspecial = false;
        }
    }

    public Integer getMinatstock() {
        return minatstock;
    }

    public void setMinatstock(Integer minatstock) {
        this.minatstock = minatstock;
    }

    public Integer getReorderlevel() {
        return reorderlevel;
    }

    public void setReorderlevel(Integer reorderlevel) {
        this.reorderlevel = reorderlevel;
    }

    public String getUnitofmeasurement() {
        return unitofmeasurement;
    }

    public void setUnitofmeasurement(String unitofmeasurement) {
        this.unitofmeasurement = unitofmeasurement;
    }

    public boolean isIsspecial() {
        return isspecial;
    }

    public void setIsspecial(boolean isspecial) {
        if (this.type == ItemType.consumable) {
            this.isspecial = isspecial;
        } else {
            this.isspecial = false;
        }
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}