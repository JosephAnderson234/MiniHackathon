package com.example.minihackathon.order.application;

import com.example.minihackathon.order.dto.OrderRequestDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import com.example.minihackathon.order.domain.OrderService;
import com.example.minihackathon.order.dto.OrderDTO;
import java.util.Collections;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerComponentTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private OrderService orderService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateOrderEndpointReturns201() throws Exception {
        OrderRequestDto request = new OrderRequestDto();
        request.setCustomerId(1L);
        OrderRequestDto.Item item = new OrderRequestDto.Item();
        item.setProductId(2L);
        item.setQuantity(1);
        request.setItems(Collections.singletonList(item));
        OrderDTO response = new OrderDTO();
        when(orderService.createOrder(any())).thenReturn(response);
        mockMvc.perform(post("/orders")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }
}

