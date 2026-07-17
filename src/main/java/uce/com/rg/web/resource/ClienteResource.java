package uce.com.rg.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.com.rg.application.service.ClienteService;
import uce.com.rg.domain.model.Cliente;

@Path("/clientes")
public class ClienteResource {

    @Inject
    private ClienteService clienteService;

    @Path("/porId/{id}")
    @GET
    public Cliente buscarPorId(@PathParam("id") Integer id) {

        return this.clienteService.buscarPorId(id);
    }

    @Path("/todos")
    @GET

    public List<Cliente> buscarTodos() {
        return this.clienteService.buscarTodos();
    }


@Path("/guardar")
@POST
public void guardar (Cliente cliente){
    this.clienteService.guardar(cliente);
}

@Path("/actualizar/{id}")
@PUT

public void actualizar(Cliente cliente,@PathParam("id")Integer id)
{
    this.clienteService.actualizar(cliente, id);
}


@Path("/eliminar/{id}")
@DELETE
public void eliminar(@PathParam("id")Integer id){
    this.clienteService.eliminar(id);
}

}
