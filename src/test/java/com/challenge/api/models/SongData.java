package com.challenge.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SongData {
    private String id;
    private String type;
    private SongAttributes attributes;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public SongAttributes getAttributes() {
        return attributes;
    }

    public void setAttributes(SongAttributes attributes) {
        this.attributes = attributes;
    }
}

