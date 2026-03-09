package com.example.GlobalCountryService.repository;

import com.example.GlobalCountryService.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Long> {
}
