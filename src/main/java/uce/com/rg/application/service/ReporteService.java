package uce.com.rg.application.service;

import java.util.List;

import com.arjuna.ats.internal.jdbc.drivers.modifiers.list;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.com.rg.domain.model.Reporte;
import uce.com.rg.infraestructure.repository.ReporteRepositoryImpl;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    public List<Reporte> buscarTodos() {
        return (List<Reporte>) this.reporteRepositoryImpl.findAll();
    }

    public void guardar(Reporte reporte) {

        this.reporteRepositoryImpl.persist(reporte);
    }

    public Reporte buscarPorId(Integer id) {

        return this.reporteRepositoryImpl.findById(id);
    }

    public void actualizar(Reporte reporteActualizado, Integer id) {
        Reporte reporteBase = this.buscarPorId(id);
        reporteBase.setEstado(reporteActualizado.getEstado());
        reporteBase.setAutor(reporteActualizado.getAutor());
        reporteBase.setDescripcion(reporteActualizado.getDescripcion());
        reporteBase.setFecha(reporteActualizado.getFecha());
        reporteBase.setTitulo(reporteActualizado.getTitulo());

        // no hace falta realizar explicitamente un update
        // porque se sincroniza automaticamente con la base de datos

    }

    public void eliminar(Integer id) {

        this.reporteRepositoryImpl.delete(this.buscarPorId(id));
    }

}