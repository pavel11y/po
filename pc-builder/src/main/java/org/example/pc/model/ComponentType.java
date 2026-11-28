package org.example.pc.model;

public enum ComponentType {
    CPU("Процессор"),
    MOTHERBOARD("Материнская плата"),
    RAM("Оперативная память"),
    GPU("Видеокарта"),
    PSU("Блок питания"),
    CASE("Корпус"),
    SSD("Накопитель"),
    COOLER("Охлаждение");

    private final String displayName;
    ComponentType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}