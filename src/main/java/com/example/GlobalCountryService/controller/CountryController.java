package com.example.GlobalCountryService.controller;

import com.example.GlobalCountryService.dto.CityDTO;
import com.example.GlobalCountryService.dto.CityRequest;
import com.example.GlobalCountryService.dto.CountryDTO;
import com.example.GlobalCountryService.dto.CountryRequest;
import com.example.GlobalCountryService.service.CityService;
import com.example.GlobalCountryService.service.CountryService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/country")
public class CountryController {

    private CountryService countryService;

    private final CityService cityService;

    public CountryController(CountryService countryService,
                             CityService cityService) {
        this.countryService = countryService;
        this.cityService = cityService;
    }

    @PostMapping
    public CountryDTO createCountry(@RequestBody CountryRequest request){
        return countryService.createCountry(request);
    }

    @GetMapping
    public List<CountryDTO> getCountries() {
        return countryService.getAllCountries();
    }

    @GetMapping("/{countryId}/cities")
    public Page<CityDTO> getCities(
            @PathVariable Long countryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return cityService.getCitiesByCountry(countryId, page, size);
    }

    @PostMapping("/cities")
    public CityDTO createCity(@RequestBody CityRequest request) {
        return cityService.createCity(request);
    }
}
