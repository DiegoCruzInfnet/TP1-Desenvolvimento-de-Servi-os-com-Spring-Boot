package br.com.infnet.tp1.tp1.service;

import br.com.infnet.tp1.tp1.exception.InvalidOperationExcepition;
import org.springframework.stereotype.Service;

@Service("divisao")
public class divisao implements OperacoesMatematicas {

    @Override
    public double calcular(double valor1, double valor2) {
        if (valor2 == 0) {
            throw new InvalidOperationExcepition("Divisão por zero não é permitida.");
        }
        return valor1 / valor2;
    }

    @Override
    public String getOperador() {
        return "/";
    }
}