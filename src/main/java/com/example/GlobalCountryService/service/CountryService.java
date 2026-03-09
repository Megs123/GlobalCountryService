package com.example.GlobalCountryService.service;

import com.example.GlobalCountryService.dto.CountryDTO;
import com.example.GlobalCountryService.dto.CountryRequest;
import com.example.GlobalCountryService.entity.Country;
import com.example.GlobalCountryService.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryService {

    private final CountryRepository countryRepository;


    public CountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public CountryDTO createCountry(CountryRequest countryRequest){
        Country country = new Country(
                countryRequest.name());
        Country saved = countryRepository.save(country);

        return new CountryDTO(saved.getId(), saved.getName());
    }

    public List<CountryDTO> getAllCountries(){
        return countryRepository.findAll()
                .stream()
                .map(c -> new CountryDTO(c.getId(), c.getName()))
                .toList();
    }
}
