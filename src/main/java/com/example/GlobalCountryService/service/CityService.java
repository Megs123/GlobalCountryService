package com.example.GlobalCountryService.service;

import com.example.GlobalCountryService.dto.CityDTO;
import com.example.GlobalCountryService.dto.CityRequest;
import com.example.GlobalCountryService.entity.City;
import com.example.GlobalCountryService.entity.Country;
import com.example.GlobalCountryService.repository.CityRepository;
import com.example.GlobalCountryService.repository.CountryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class CityService {

    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;

    public CityService(CityRepository cityRepository,
                       CountryRepository countryRepository) {
        this.cityRepository = cityRepository;
        this.countryRepository = countryRepository;
    }
    public CityDTO createCity(CityRequest request) {

        Country country = countryRepository.findById(request.countryId())
                .orElseThrow(() -> new RuntimeException("Country not found"));

        City city = new City(
                request.name(),
                country
        );

        City saved = cityRepository.save(city);

        return new CityDTO(
                saved.getId(),
                saved.getName()
        );
    }
    public Page<CityDTO> getCitiesByCountry(Long countryId, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return cityRepository
                .findByCountryId(countryId, pageable)
                .map(city -> new CityDTO(
                        city.getId(),
                        city.getName()
                ));
    }
}
