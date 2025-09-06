package com.alex32ti.mfws.model;

import lombok.Getter;

@Getter
public enum PersonTypeEnum {
    LegalPerson("LegalPerson","Legal Person",1),
    NaturalPerson("NaturalPerson", "Natural Person",2);

    private final String name;
    private final String description;
    private final int id;

    PersonTypeEnum(String name, String description, int id) {
        this.name = name;
        this.description = description;
        this.id = id;

    }

    public static PersonTypeEnum fromId(int id) {
        for (PersonTypeEnum p : PersonTypeEnum.values()) {
            if (p.getId()== id) {
                return p;
            }
        }
        throw new IllegalArgumentException("Invalid number: " + id);
    }

    public int getId() {
        return id;
    }
}
