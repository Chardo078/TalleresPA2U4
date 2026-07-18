package uce.com.rg.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaService cuentaBancariaService;

    @Inject
    private MailService mailService;

    @Inject
    private AuditoriaService auditoriaService;

    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        // imprimir el id del hilo

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO  " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());

        long tiempoInicio = System.currentTimeMillis();
        BigDecimal saldoDestino = this.cuentaBancariaService.agregarMonto(cuentaDestino, monto);

        BigDecimal saldoOrigen = this.cuentaBancariaService.restarMonto(cuentaDestino, monto);
        this.mailService.enviarMail("cuentadestino@gmail.com", "asunto", "cuerpo");
        this.auditoriaService.guardar("auditoria");

        String mensaje = "se realizo con exito , su saldo destino es: " + saldoDestino + "su saldo origen es : "
                + saldoOrigen;

        long tiempoFin = System.currentTimeMillis();
        long tiempoDemora = tiempoFin - tiempoInicio;
        System.out.println("TIEMPO DE DEMORA:" + tiempoDemora + " ms");

        return mensaje;
    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        // imprimir el id del hilo

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO  " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());

        long tiempoInicio = System.currentTimeMillis();
        Uni<BigDecimal> saldoDestino = this.cuentaBancariaService.agregarMontoPromesa(cuentaDestino, monto);

        Uni<BigDecimal> saldoOrigen = this.cuentaBancariaService.restarMontoPromesa(cuentaDestino, monto);
        this.mailService.enviarMail("cuentadestino@gmail.com", "asunto", "cuerpo");
        this.auditoriaService.guardar("auditoria");

        String mensajeFinal = Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(resultado -> {

            String mensaje = "se realizo con exito , su saldo destino es: " + resultado.getItem1()
                    + "su saldo origen es : "
                    + resultado.getItem2();
            return mensaje;

        }).toString();

        long tiempoFin = System.currentTimeMillis();
        long tiempoDemora = tiempoFin - tiempoInicio;
        System.out.println("TIEMPO DE DEMORA:" + tiempoDemora + " ms");

        return mensajeFinal;
    }

}
