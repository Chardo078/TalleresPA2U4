package uce.com.rg.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

    public BigDecimal agregarMonto(String numeroCuenta, BigDecimal monto) {
        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO facturaservice " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        BigDecimal saldo = BigDecimal.valueOf(1000);
        saldo = saldo.add(monto);
        return saldo;
    }

    public BigDecimal restarMonto(String numeroCuenta, BigDecimal monto) {

        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO facturaservice " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
    }

    public Uni<BigDecimal> agregarMontoPromesa(String numeroCuenta, BigDecimal monto) {

        return Uni.createFrom().item(this.agregarMonto(numeroCuenta, monto));
    }

    public Uni<BigDecimal> restarMontoPromesa(String numeroCuenta, BigDecimal monto) {

        return Uni.createFrom().item(
                this.restarMonto(numeroCuenta, monto));

    }
}
