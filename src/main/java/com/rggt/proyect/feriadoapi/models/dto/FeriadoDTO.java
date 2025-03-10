package com.rggt.proyect.feriadoapi.models.dto;

import lombok.*;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@ToString
public class FeriadoDTO {
    private String status;
    private List<DataDTO> data;

    public FeriadoDTO() {
    }

}
