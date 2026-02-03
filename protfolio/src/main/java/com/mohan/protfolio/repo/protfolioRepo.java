package com.mohan.protfolio.repo;

import com.mohan.protfolio.model.Protfolio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface protfolioRepo extends JpaRepository<Protfolio, Long> {
}
