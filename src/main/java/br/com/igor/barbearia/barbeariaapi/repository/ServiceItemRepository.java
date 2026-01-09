package br.com.igor.barbearia.barbeariaapi.repository;

import br.com.igor.barbearia.barbeariaapi.entity.ServiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceItemRepository extends JpaRepository<ServiceItem, Long> {
}
