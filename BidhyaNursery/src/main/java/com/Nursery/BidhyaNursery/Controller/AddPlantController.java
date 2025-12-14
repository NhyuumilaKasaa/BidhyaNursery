package com.Nursery.BidhyaNursery.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

import com.Nursery.BidhyaNursery.Model.AddPlantModel;
import com.Nursery.BidhyaNursery.Repository.AddPlantRepository;

@Controller
public class AddPlantController {
    @Autowired
    private AddPlantRepository addPlantRepository;

    @PostMapping("/AddPlant")
    public String addPlant(
        @RequestParam String plant_category,
        @RequestParam String plant_type,
        @RequestParam String plant_name,
        @RequestParam Long plant_price,
        @RequestParam("plant_image") MultipartFile file
    ) throws IOException {
        AddPlantModel plant=new AddPlantModel();

        plant.setPlantCategory(plant_category);
        plant.setPlantType(plant_type);
        plant.setPlantName(plant_name);
        plant.setPlantPrice(plant_price);
        plant.setPlantImage(file.getBytes());
        addPlantRepository.save(plant);

        return "redirect:/AddPlants";
    }
}
