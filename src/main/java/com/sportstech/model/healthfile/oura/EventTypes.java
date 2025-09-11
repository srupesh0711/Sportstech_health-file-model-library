package com.sportstech.model.healthfile.oura;

/**
 * Represents the type of operation being performed on an API subscription.
 */
public enum EventTypes {
    create("create"),
    update("update"),
    delete("delete");

    private final String value;

    EventTypes(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
