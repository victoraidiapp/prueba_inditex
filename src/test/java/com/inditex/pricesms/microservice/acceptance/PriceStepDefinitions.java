package com.inditex.pricesms.microservice.acceptance;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.inditex.pricesms.infrastructure.controller.dto.PriceRS;

import org.springframework.beans.factory.annotation.Autowired;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
public class PriceStepDefinitions {

    @Autowired
    private TestRestTemplate restTemplate;

    private Long brandId;
    private Long productId;
    private LocalDateTime queryDate;
    private ResponseEntity<PriceRS> response;
    private String endpoint;

    @Given("Endpoint disponible")
    public void theApplicationIsRunning() {
        log.info("Verifying prices API availability");
        assertNotNull(restTemplate, "TestRestTemplate should be available");
    }

    @And("La marca es {long}")
    public void iHaveABrandId(Long id) {
        this.brandId = id;
        log.info("Set brand ID: {}", brandId);
    }

    @And("El producto es {long}")
    public void iHaveAProductId(Long id) {
        this.productId = id;
        log.info("Set product ID: {}", productId);
    }

    @And("La fecha es {string}")
    public void iQueryForAPriceAtDate(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.queryDate = LocalDateTime.parse(dateString, formatter);
        log.info("Set query date: {}", queryDate);
    }

    @When("Realizo la peticion")
    public void iRequestThePriceViaGet() {
        endpoint = String.format("/prices/%d/%d/%s",
                brandId,
                productId,
                queryDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));

        log.info("Requesting endpoint: {}", endpoint);

        response = restTemplate.getForEntity(
                endpoint,
                PriceRS.class
        );

        log.info("Response status: {}", response.getStatusCode());
    }

    @Then("La respuesta es OK")
    public void theResponseStatusShouldBeOK() {
        assertEquals(HttpStatus.OK, response.getStatusCode(),
                "Expected status code 200 OK, but got " + response.getStatusCode());
        log.info("Response status validated: OK");
    }

    @And("La respuesta tiene un precio")
    public void theResponseShouldContainAPrice() {
        assertNotNull(response.getBody(), "Response body should not be null");
        PriceRS priceRS = response.getBody();

        assertNotNull(priceRS.getBrandId(), "Brand ID should not be null");
        assertNotNull(priceRS.getProductId(), "Product ID should not be null");
        assertNotNull(priceRS.getPrice(), "Price should not be null");
        assertNotNull(priceRS.getCurrency(), "Currency should not be null");

        log.info("Price response validated - Brand: {}, Product: {}, Price: {}",
                priceRS.getBrandId(), priceRS.getProductId(), priceRS.getPrice());
    }



    @Then("La respuesta debe ser SIN CONTENIDO")
    public void theResponseStatusShouldBeNoContent() {
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode(),
                "Expected status code 204 NO_CONTENT, but got " + response.getStatusCode());
        log.info("Response status validated: NO_CONTENT");
    }

    @And("El cuerpo de la respuesta debe estar vacío")
    public void theResponseBodyShouldBeEmpty() {
        assertNull(response.getBody(),
                "Response body should be null for NO_CONTENT status");
        log.info("Response body emptiness validated");
    }

    @And("El precio es {double}")
    public void thePriceShouldBe(Double expectedPrice) {
        assertNotNull(response.getBody(), "Response body should not be null");
        BigDecimal price = response.getBody().getPrice();
        assertEquals(0, price.compareTo(BigDecimal.valueOf(expectedPrice)),
                "Expected price: " + expectedPrice + ", but got: " + price);
        log.info("Price validation passed: {}", price);
    }


}
