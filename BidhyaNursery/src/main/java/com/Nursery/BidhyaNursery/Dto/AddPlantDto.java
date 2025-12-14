package com.Nursery.BidhyaNursery.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class AddPlantDto {
    private Long pid;
    private String plant_category;
    private String plant_type;
    private String plant_name;
    private Long plant_price;
    private byte[] plant_image;
}