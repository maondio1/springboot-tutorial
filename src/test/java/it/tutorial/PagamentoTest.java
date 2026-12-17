package it.tutorial;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PagamentoTest {

    @Test
    void autorizzazioneCambiaLoStato() {
        Pagamento pagamento = new Pagamento(
                1,
                new BigDecimal("27.00"),
                "EUR"
        );

        pagamento.autorizza();

        assertEquals("AUTORIZZATO", pagamento.getStatus());
    }

    @Test
    void catturaPagamentoRicevutoLanciaEccezione() {
        Pagamento pagamento = new Pagamento(
                1,
                new BigDecimal("27.00"),
                "EUR"
        );

        assertThrows(IllegalStateException.class, pagamento::cattura);
    }
}

