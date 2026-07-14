package uce.com.rg.infraestructure.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.com.rg.domain.model.Cliente;

@Transactional
@ApplicationScoped
public class ClienteRepositoryImpl implements PanacheRepositoryBase <Cliente,Integer> {




}
