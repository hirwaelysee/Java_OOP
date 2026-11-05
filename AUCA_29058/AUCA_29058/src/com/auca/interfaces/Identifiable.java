package com.auca.interfaces;

public interface Identifiable {
    String id_prefix = "";
    int min_id_length = 0;
    int max_id_length = 0;
    String id_separator = "";
    String default_status = "";
    int entity_version = 0;

    String getId();
    String getDisplayName();
    boolean isActive();
}
