package br.com.igor.barbearia.barbeariaapi.controller;

import br.com.igor.barbearia.barbeariaapi.entity.ServiceItem;
import br.com.igor.barbearia.barbeariaapi.service.ServiceItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceItemController {

    private final ServiceItemService service;

    public ServiceItemController(ServiceItemService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceItem create(@RequestBody ServiceItem serviceItem) {
        return service.create(serviceItem);
    }

    @GetMapping
    public List<ServiceItem> list() {
        return service.findAllActive();
    }
}

