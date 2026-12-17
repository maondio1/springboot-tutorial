package it.tutorial;

import org.springframework.stereotype.Service;
import java.util.List;
import java.math.BigDecimal;

@Service
public class PagamentoService {
    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    public Pagamento creaPagamento(BigDecimal amount, String currency){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            return null;
        } else if (currency == null || currency.isBlank()) {
            currency = "EUR";
        }

        Pagamento nuovo = new Pagamento(
                pagamentoRepository.findAll().size() +1,
                amount,
                currency
        );
        pagamentoRepository.save(nuovo);
        return nuovo;
    }

    public List<Pagamento> elencoPagamento() {
        return pagamentoRepository.findAll();
    }

    public Pagamento trovaPerId(int id) {
        return pagamentoRepository.findById(id).orElse(null);
    }

    public Pagamento autorizza(int id) {
        Pagamento pagamento = pagamentoRepository.findById(id).orElse(null);

        if (pagamento == null) {
            return null;
        }

        pagamento.autorizza();
        return pagamentoRepository.save(pagamento);
    }

    public Pagamento annullaAutorizzazione(int id) {
        Pagamento pagamento = pagamentoRepository.findById(id).orElse(null);

        if (pagamento == null) {
            return null;
        }

        pagamento.annullaAutorizzazione();
        return pagamentoRepository.save(pagamento);
    }

    public Pagamento cattura(int id) {
        Pagamento pagamento = pagamentoRepository.findById(id).orElse(null);

        if (pagamento == null) {
            return null;
        }

        pagamento.cattura();
        return pagamentoRepository.save(pagamento);

    }
}

