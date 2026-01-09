package com.challenge.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DataResponse {
    private List<SongData> data;

    public List<SongData> getData() {
        return data;
    }

    public void setData(List<SongData> data) {
        this.data = data;
    }
}
