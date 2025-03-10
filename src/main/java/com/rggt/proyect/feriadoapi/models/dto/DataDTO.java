package com.rggt.proyect.feriadoapi.models.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@ToString
public class DataDTO {

    private String date;
    private String title;
    private String type;
    private Boolean inalienable;
    private String extra;

    public DataDTO() {
    }

}