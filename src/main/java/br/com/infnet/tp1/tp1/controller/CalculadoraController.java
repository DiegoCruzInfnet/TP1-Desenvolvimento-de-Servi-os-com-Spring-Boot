package br.com.infnet.tp1.tp1.controller;

import br.com.infnet.tp1.tp1.dto.ResultadoResponse;
import br.com.infnet.tp1.tp1.service.OperacoesMatematicas;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/api")
public class CalculadoraController {

    private final Map<String, OperacoesMatematicas> operacoes;

    public CalculadoraController(Map<String, OperacoesMatematicas> operacoes) {
        this.operacoes = operacoes;
    }

    private ResultadoResponse executar(String operacao, double a, double b) {
        OperacoesMatematicas op =  operacoes.get(operacao);
        double resultado = op.calcular(a, b);
        String expressao = a + " " + op.getOperador() + " " + b + " = " + resultado;
        return new ResultadoResponse(expressao, resultado);
    }

    @RequestMapping(value = "/adicao", method = RequestMethod.GET)
    public ResultadoResponse adicao(@RequestParam double a, @RequestParam double b) {
        return executar("adicao", a, b);

    }

    @RequestMapping(value = "/adicao", method = RequestMethod.POST)
    public ResultadoResponse adicaoPost(@RequestBody Map<String, Object> body) {
        double a = ((Number) body.get("a")).doubleValue();
        double b = ((Number) body.get("b")).doubleValue();
        return executar("adicao", a, b);
    }

    @RequestMapping(value = "/subtracao", method = RequestMethod.GET)
    public ResultadoResponse subtracao(@RequestParam double a, @RequestParam double b) {
        return executar("subtracao", a, b);
    }

    @RequestMapping(value = "/subtracao", method = RequestMethod.POST)
    public ResultadoResponse subtracaoPost(@RequestBody Map<String, Object> body) {
        double a = ((Number) body.get("a")).doubleValue();
        double b = ((Number) body.get("b")).doubleValue();
        return executar("subtracao", a, b);
    }

    @RequestMapping(value = "/divisao", method = RequestMethod.GET)
    public ResultadoResponse divisao(@RequestParam double a, @RequestParam double b) {
        return executar("divisao", a, b);
    }

    @RequestMapping(value = "/divisao", method = RequestMethod.POST)
    public ResultadoResponse divisaoPost(@RequestBody Map<String, Object> body) {
        double a = ((Number) body.get("a")).doubleValue();
        double b = ((Number) body.get("b")).doubleValue();
        return executar("divisao", a, b);
    }

    @RequestMapping(value = "/multiplicacao", method = RequestMethod.GET)
    public ResultadoResponse multiplicacao(@RequestParam double a, @RequestParam double b) {
        return executar("multiplicacao", a, b);
    }

    @RequestMapping(value = "/multiplicacao", method = RequestMethod.POST)
    public ResultadoResponse multiplicacaoPost(@RequestBody Map<String, Object> body) {
        double a = ((Number) body.get("a")).doubleValue();
        double b = ((Number) body.get("b")).doubleValue();
        return executar("multiplicacao", a, b);
    }

    @RequestMapping(value = "/exponenciacao", method = RequestMethod.GET)
    public ResultadoResponse exponenciacao(@RequestParam double a, @RequestParam double b) {
        return executar("exponenciacao", a, b);
    }

    @RequestMapping(value = "/exponenciacao", method = RequestMethod.POST)
    public ResultadoResponse exponenciacaoPost(@RequestBody Map<String, Object> body) {
        double a = ((Number) body.get("a")).doubleValue();
        double b = ((Number) body.get("b")).doubleValue();
        return executar("exponenciacao", a, b);
    }

}