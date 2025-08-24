package com.example.postman1.rep;

import com.example.postman1.entity.Bca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BcaImp extends JpaRepository<Bca,Long> {
}
