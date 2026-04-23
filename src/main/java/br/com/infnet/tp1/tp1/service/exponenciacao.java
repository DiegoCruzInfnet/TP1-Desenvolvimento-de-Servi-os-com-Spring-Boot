package br.com.infnet.tp1.tp1.service;

import org.springframework.stereotype.Service;

@Service("exponenciacao")
public class exponenciacao implements OperacoesMatematicas{
    @Override
    public double calcular(double valor1, double valor2) {
        return Math.pow(valor1, valor2);
    }

    @Override
    public String getOperador() {
        return "^";
    }
}
