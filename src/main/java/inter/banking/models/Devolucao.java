package inter.banking.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a refund listed in the details of an enriched transaction.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Devolucao {

    @JsonProperty("valor")
    private String valor;

    @JsonProperty("data")
    private String data;

    @JsonProperty("motivo")
    private String motivo;

    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
}
