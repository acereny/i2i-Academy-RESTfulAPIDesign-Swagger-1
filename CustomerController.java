package com.i2i_academy.customer_api.controller;

import com.i2i_academy.customer_api.dto.CustomerRequestDto;
import com.i2i_academy.customer_api.dto.CustomerResponseDto;
import com.i2i_academy.customer_api.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Tag(name = "Customer API", description = "Müşteri CRUD işlemleri")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Yeni müşteri oluştur")
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponseDto create(@Valid @RequestBody CustomerRequestDto dto) {
        return customerService.create(dto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "ID'ye göre müşteri getir")
    public CustomerResponseDto getById(@PathVariable Long id) {
        return customerService.getById(id);
    }

    @GetMapping
    @Operation(summary = "Tüm müşterileri listele")
    public List<CustomerResponseDto> getAll() {
        return customerService.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Müşteri bilgilerini güncelle")
    public CustomerResponseDto update(@PathVariable Long id, @Valid @RequestBody CustomerRequestDto dto) {
        return customerService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Müşteriyi sil")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        customerService.delete(id);
    }
}
