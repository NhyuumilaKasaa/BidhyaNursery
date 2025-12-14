package com.Nursery.BidhyaNursery.Services;

import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.Nursery.BidhyaNursery.Model.AddPlantModel;
import com.Nursery.BidhyaNursery.Repository.AddPlantRepository;

@Service
public class AddPlantService {

    @Autowired
    private AddPlantRepository addPlantRepository;

    public AddPlantModel getPlantByPid(Long pid){
        return addPlantRepository.findByPid(pid);
    }  
    
    public List<AddPlantModel> getPlantsByCategory(String plantCategory){
        return addPlantRepository.findByPlantCategory(plantCategory);
    }


}
