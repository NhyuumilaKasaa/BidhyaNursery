package com.Nursery.BidhyaNursery.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;

@Data
@Entity
@Table(name = "Plants")

public class AddPlantModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="pid", nullable = false, unique = true)
    private Long pid;

    @Column(name="plant_category")
    private String plantCategory;

    @Column(name="plant_type")
    private String plantType;

    @Column(name="plant_name")
    private String plantName;

    @Column(name="plant_price")
    private Long plantPrice;

    //@Column(name="plant_image")
    //private String plantImage;

    @Lob
    @Column(name="plant_image", columnDefinition="LONGBLOB")
    private byte[] plantImage;
}
