package com.api_rest_cerveja.repository;

import com.api_rest_cerveja.model.Beer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeerRepository  extends JpaRepository<Beer, Long> {
}
