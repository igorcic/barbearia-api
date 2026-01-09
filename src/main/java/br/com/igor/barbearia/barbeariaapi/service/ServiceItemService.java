package br.com.igor.barbearia.barbeariaapi.service;


import br.com.igor.barbearia.barbeariaapi.entity.ServiceItem;
import br.com.igor.barbearia.barbeariaapi.repository.ServiceItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceItemService {

    private final ServiceItemRepository repository;

    public ServiceItemService(ServiceItemRepository repository) {
        this.repository = repository;
    }

    public ServiceItem create(ServiceItem service) {
        return repository.save(service);
    }

    public List<ServiceItem> findAllActive() {
        return repository.findAll()
                .stream()
                .filter(ServiceItem::getActive)
                .toList();
    }
}
