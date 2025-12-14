package com.Nursery.BidhyaNursery.Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Nursery.BidhyaNursery.Model.LoginModel;

@Repository
public interface LoginRepository extends JpaRepository<LoginModel, Long>{
    LoginModel findByLid(Long lid);
} 

