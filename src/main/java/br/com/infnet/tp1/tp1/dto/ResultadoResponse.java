package br.com.infnet.tp1.tp1.dto;

public class ResultadoResponse {
    private String expressao;
    private double resultado;

    public ResultadoResponse(String expressao, double resultado) {
        this.expressao = expressao;
        this.resultado = resultado;
    }

    public String getExpressao() {
        return expressao;
    }

    public double getResultado() {
        return resultado;
    }

}
