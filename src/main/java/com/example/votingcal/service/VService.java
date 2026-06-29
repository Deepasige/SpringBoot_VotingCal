package com.example.votingcal.service;

import com.example.votingcal.Repo.VRepo;
import com.example.votingcal.entity.VEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class VService {

    @Autowired
    private VRepo repo;

    public VEntity storeData(VEntity v)
    {

        if(v.getAge()>=18){
            v.setEligible(true);
        }
      return  repo.save(v);
    }


}
