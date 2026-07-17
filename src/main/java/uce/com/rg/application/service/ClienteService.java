package uce.com.rg.application.service;


import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.com.rg.domain.model.Cliente;
import uce.com.rg.infraestructure.repository.ClienteRepositoryImpl;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl clienteRepositoryImpl;

    public List<Cliente> buscarTodos() {
        return this.clienteRepositoryImpl.findAll().list();

    }

    public void guardar(Cliente cliente) {

        this.clienteRepositoryImpl.persist(cliente);
    }

    public Cliente buscarPorId(Integer id) {

        return this.clienteRepositoryImpl.findById(id);

    }

    public void actualizar(Cliente cliActualizado, Integer id) {

        Cliente clienteBase = this.buscarPorId(id);

        clienteBase.setCedula(cliActualizado.getCedula());
        clienteBase.setEdad(cliActualizado.getEdad());
        clienteBase.setNombre(cliActualizado.getNombre());
    }

    public void eliminar(Integer id) {

        this.clienteRepositoryImpl.delete(this.buscarPorId(id));
    }

}
