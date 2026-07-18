package uce.com.rg.web.resource;

import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import uce.com.rg.application.service.TransferenciaService;

@Path("/transferencia")
public class RecursoTransferencia {

    @Inject
    private TransferenciaService transferenciaService;
    // jerarquia post , put ,delete ,get

    @Path("/realizar")
    @POST
    public String realizarTransferencia(TransferenciaResource transferencia) {

        return this.transferenciaService.realizarTransferencia(transferencia.getCuentaOrigen(),
                transferencia.getCuentaDestino(), transferencia.getMonto());
    }

    @Path("/realizarReactivo")
    @POST
    public String realizarTransferenciarReactiva(TransferenciaResource transferencia) {

        return this.transferenciaService.realizarTransferenciaReactiva(transferencia.getCuentaOrigen(),
                transferencia.getCuentaDestino(), transferencia.getMonto());
    }
}
