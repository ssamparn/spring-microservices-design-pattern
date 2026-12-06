package com.example.hexagonalarchitecturepatternsecondapproach.adapters;

import com.example.hexagonalarchitecturepatternsecondapproach.infrastructure.adapters.input.data.response.ProductCreateResponse;
import com.example.hexagonalarchitecturepatternsecondapproach.infrastructure.adapters.input.data.response.ProductQueryResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.datasource.url=jdbc:h2:mem:product-rest-tests")
class ProductRestAdapterTests {

    @LocalServerPort
    private int port;

    private RestClient client;

    @BeforeEach
    void setUp() {
        client = RestClient.create("http://localhost:" + port + "/v1");
    }

    @Test
    void createsProductsWithGeneratedIdsAndRetrievesThem() {
        ProductCreateResponse first = createProduct(Map.of("name", "First", "description", "First product"));
        ProductCreateResponse second = createProduct(Map.of("name", "Second", "description", "Second product"));

        assertNotNull(first.getId());
        assertNotNull(second.getId());
        assertNotEquals(first.getId(), second.getId());

        ProductQueryResponse retrieved = client.get().uri("/products/{id}", first.getId())
                .retrieve().body(ProductQueryResponse.class);

        assertNotNull(retrieved);
        assertEquals(first.getId(), retrieved.getId());
        assertEquals("First", retrieved.getName());
        assertEquals("First product", retrieved.getDescription());
    }

    @Test
    void suppliedIdDoesNotUpdateAnExistingProduct() {
        ProductCreateResponse original = createProduct(Map.of("name", "Original", "description", "Original product"));
        ProductCreateResponse created = createProduct(Map.of("id", original.getId(),
                "name", "New", "description", "New product"));

        assertNotEquals(original.getId(), created.getId());
        ProductQueryResponse retrieved = client.get().uri("/products/{id}", original.getId())
                .retrieve().body(ProductQueryResponse.class);
        assertNotNull(retrieved);
        assertEquals("Original", retrieved.getName());
    }

    @Test
    void suppliedNonexistentIdDoesNotCauseOptimisticLockingFailure() {
        ProductCreateResponse created = createProduct(Map.of("id", Long.MAX_VALUE,
                "name", "New", "description", "New product"));

        assertNotNull(created.getId());
        assertNotEquals(Long.MAX_VALUE, created.getId());
    }

    @Test
    void rejectsInvalidProductsAndReturnsNotFoundForMissingProducts() {
        assertThrows(HttpClientErrorException.BadRequest.class, () ->
                client.post().uri("/products").body(Map.of("name", "", "description", ""))
                        .retrieve().toBodilessEntity());
        assertThrows(HttpClientErrorException.NotFound.class, () ->
                client.get().uri("/products/{id}", Long.MAX_VALUE).retrieve().toBodilessEntity());
    }

    private ProductCreateResponse createProduct(Map<String, ?> request) {
        ResponseEntity<ProductCreateResponse> response = client.post().uri("/products").body(request)
                .retrieve().toEntity(ProductCreateResponse.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        return response.getBody();
    }
}
