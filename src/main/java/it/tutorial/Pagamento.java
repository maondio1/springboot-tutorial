package it.tutorial;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Pagamento {

    @Id
    private int id;
    private BigDecimal amount;
    private String currency;
    private String status;

    protected Pagamento() {
    }

    public Pagamento(int id, BigDecimal amount, String currency) {
        this.id = id;
        this.amount = amount;
        this.currency = currency;
        this.status = "RICEVUTO";
    }

    public int getId() {
        return id;
    }
    public BigDecimal getAmount() {return amount;}
    public String getCurrency() {return currency;}
    public String getStatus() {return status;}

    public void autorizza() {
        if (!"RICEVUTO".equals(this.status)) {
            throw new IllegalStateException(
                    "Si può accettare solo un pagamento ricevuto"
            );
        }
        this.status = "AUTORIZZATO";
    }

    public void annullaAutorizzazione() {
        if (!"AUTORIZZATO".equals(this.status)) {
            throw new IllegalStateException(
                    "Si può annullare solo un pagamento autorizzato"
            );
        }
        this.status = "ANNULLATO";
    }

    public void cattura() {
        if (!"AUTORIZZATO".equals(this.status)) {
            throw new IllegalStateException(
                    "Si può catturare solo un pagamento autorizzato"
            );
        }
        this.status = "CATTURATO";
    }
}
