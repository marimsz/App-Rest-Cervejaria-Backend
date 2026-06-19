package com.api_rest_cerveja.service;

import com.api_rest_cerveja.model.Beer;
import com.api_rest_cerveja.repository.BeerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.AssertionsKt.assertNotNull;

@SpringBootTest
public class BeerServiceIntegrationTest {

    @Autowired
    private BeerService service;

    @Autowired
    private BeerRepository repository;

    @Test
    void deveSalvarNoBanco(){
        Beer beer = new Beer();
        beer.setNome("Heineken");
        beer.setQuantidade(100);

        Beer salvo = service.salvar(beer);

        assertNotNull(salvo.getId());
    }
}
