package com.bbu.bbu_payment_api.Repository;

import com.bbu.bbu_payment_api.Entity.Degrees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DegreeRepository extends JpaRepository<Degrees, Integer> {

}
