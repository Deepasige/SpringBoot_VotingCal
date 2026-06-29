package com.example.votingcal.controller;

import com.example.votingcal.entity.VEntity;
import com.example.votingcal.service.VService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VCon {
    @Autowired
    private VService ser;

    @PostMapping("/add")
    public VEntity add(@RequestBody VEntity v)
    {
        return ser.storeData(v);
    }
}
