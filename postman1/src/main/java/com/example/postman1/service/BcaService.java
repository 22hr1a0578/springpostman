package com.example.postman1.service;

import com.example.postman1.entity.Bca;
import com.example.postman1.rep.BcaImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BcaService {
    @Autowired
    BcaImp bcaImp;
    public List<Bca> getALL(){
        return bcaImp.findAll();
    }
}
