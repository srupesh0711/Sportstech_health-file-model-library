package com.sportstech.model.healthfile.oura;

/**
 * Represents different types of data that can be subscribed to within a scope.
 */
public enum DataTypes {
    tag("tag"),
    enhanced_tag("enhanced_tag"),
    workout("workout"),
    session("session"),
    sleep("sleep"),
    daily_sleep("daily_sleep"),
    daily_readiness("daily_readiness"),
    daily_activity("daily_activity"),
    daily_spo2("daily_spo2"),
    sleep_time("sleep_time"),
    rest_mode_period("rest_mode_period"),
    ring_configuration("ring_configuration"),
    daily_stress("daily_stress"),
    daily_cardiovascular_age("daily_cardiovascular_age"),
    daily_resilience("daily_resilience"),
    vo2_max("vo2_max");

    private final String value;

    DataTypes(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
