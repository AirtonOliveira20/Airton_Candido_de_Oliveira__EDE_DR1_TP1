package com.brunowbbs.aula.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculadora")
public class PrimeiroController {

    @GetMapping("somar")
    public double metodoParaSomar(@RequestParam double valor1, @RequestParam double valor2){
        return valor1 + valor2;
    }
    @GetMapping("subtrair")
    public double metodoParaSubtrair(@RequestParam double valor1, @RequestParam double valor2){
        return valor1 - valor2;
    }
    @PostMapping ("multiplicar")
    public double metodoParaMultiplicar(@RequestParam double valor1, @RequestParam double valor2){
        return valor1 * valor2;
    }
    @PostMapping("dividir")
    public double metodoParaDividir(@RequestParam double valor1, @RequestParam double valor2){
        return valor1 / valor2;
    }

    @PostMapping("potencia")
    public double metodoParaPotencia(@RequestParam double valor1, @RequestParam double valor2){
        return  Math.pow(valor1, valor2);
    }


}

