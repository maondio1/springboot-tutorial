package it.tutorial;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@AutoConfigureTestRestTemplate
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PagamentoControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate http;

    @Test
    void creaPagamentoERifiutaCatturaPrematura() {
        NuovoPagamentoRequest richiesta = nuovoPagamentoRequest();

        ResponseEntity<Pagamento> creazione = http.postForEntity(
                "http://localhost:" + port + "/api/pagamenti",
                richiesta,
                Pagamento.class
        );

        assertThat(creazione.getStatusCode().value()).isEqualTo(201);
        assertThat(creazione.getBody()).isNotNull();
        Pagamento pagamentoCreato = creazione.getBody();
        assertThat(pagamentoCreato.getStatus()).isEqualTo("RICEVUTO");

        String urlCattura = "http://localhost:" + port
                + "/api/pagamenti/" + pagamentoCreato.getId()
                + "/cattura-pagamento";
        ResponseEntity<String> cattura = http.postForEntity(
                urlCattura,
                null,
                String.class
        );

        assertThat(cattura.getStatusCode().value()).isEqualTo(409);

        ResponseEntity<Pagamento> rilettura = http.getForEntity(
                "http://localhost:" + port + "/api/pagamenti/" + pagamentoCreato.getId(),
                Pagamento.class
        );

        assertThat(rilettura.getStatusCode().value()).isEqualTo(200);
        assertThat(rilettura.getBody()).isNotNull();
        assertThat(rilettura.getBody().getStatus()).isEqualTo("RICEVUTO");
    }

    private NuovoPagamentoRequest nuovoPagamentoRequest() {
        NuovoPagamentoRequest request = new NuovoPagamentoRequest();
        request.setAmount(new BigDecimal("27.00"));
        request.setCurrency("EUR");
        return request;
    }
}
