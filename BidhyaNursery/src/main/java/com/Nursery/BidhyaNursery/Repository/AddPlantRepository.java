package com.Nursery.BidhyaNursery.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.Nursery.BidhyaNursery.Model.AddPlantModel;

@Repository
public interface AddPlantRepository extends JpaRepository<AddPlantModel, Long> {
    AddPlantModel findByPid(Long pid);
    List<AddPlantModel> findByPlantCategory(String plantCategory);
}
