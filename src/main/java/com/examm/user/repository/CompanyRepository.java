package com.examm.user.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examm.user.model.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

	Optional<Company> findByCompanyName(String companyName);
	
}

