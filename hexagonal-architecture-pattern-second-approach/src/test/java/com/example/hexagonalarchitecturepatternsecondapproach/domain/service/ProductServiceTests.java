package com.example.hexagonalarchitecturepatternsecondapproach.domain.service;

import com.example.hexagonalarchitecturepatternsecondapproach.application.ports.output.ProductEventPublisher;
import com.example.hexagonalarchitecturepatternsecondapproach.application.ports.output.ProductOutputPort;
import com.example.hexagonalarchitecturepatternsecondapproach.domain.event.ProductCreatedEvent;
import com.example.hexagonalarchitecturepatternsecondapproach.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

class ProductServiceTests {

    @Test
    void publishesTheGeneratedIdFromTheSavedProduct() {
        ProductOutputPort outputPort = mock(ProductOutputPort.class);
        ProductEventPublisher eventPublisher = mock(ProductEventPublisher.class);
        ProductService service = new ProductService(outputPort, eventPublisher);
        Product request = Product.builder().name("Product").description("Description").build();
        Product saved = Product.builder().id(2L).name("Product").description("Description").build();
        when(outputPort.saveProduct(request)).thenReturn(saved);

        assertSame(saved, service.createProduct(request));

        ArgumentCaptor<ProductCreatedEvent> event = ArgumentCaptor.forClass(ProductCreatedEvent.class);
        verify(eventPublisher).publishProductCreatedEvent(event.capture());
        assertEquals(saved.getId(), event.getValue().getId());
    }
}
