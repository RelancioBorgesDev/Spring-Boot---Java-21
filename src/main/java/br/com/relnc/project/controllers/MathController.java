package br.com.relnc.project.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/math")
public class MathController {

    @GetMapping("/sum/{a}/{b}")
    public Double sum(@PathVariable Double a, @PathVariable Double b) {
        return a + b;
    }

    @GetMapping("/sub/{a}/{b}")
    public Double sub(@PathVariable Double a, @PathVariable Double b) {
        return a - b;
    }

    @GetMapping("/mult/{a}/{b}")
    public Double mult(@PathVariable Double a, @PathVariable Double b) {
        return a * b;
    }

    @GetMapping("/div/{a}/{b}")
    public Double div(@PathVariable Double a, @PathVariable Double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    @GetMapping("/mean/{a}/{b}")
    public Double mean(@PathVariable Double a, @PathVariable Double b) {
        return (a + b) / 2;
    }

    @GetMapping("/sqrt/{a}")
    public Double sqrt(@PathVariable Double a) {
        if (a < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(a);
    }
}