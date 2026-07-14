package uce.com.rg.web.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import uce.com.rg.application.service.ReporteService;
import uce.com.rg.domain.model.Reporte;

@Path("/reportes")
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    public Reporte buscarPorId(Integer id) {
        return this.reporteService.buscarPorId(id);
    }

}
