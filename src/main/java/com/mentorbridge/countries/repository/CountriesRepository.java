package com.mentorbridge.countries.repository;

import com.mentorbridge.countries.entity.CountriesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountriesRepository extends JpaRepository<CountriesEntity,Long> {
}
