package calculadora_com_Spring.Boot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import calculadora_com_Spring.Boot.entities.Aprimorar;

@RestController
@RequestMapping("/calcular")
public class ControlesMatematicos {

    @GetMapping("/somar/{a}/{b}")
    public Aprimorar somar(@PathVariable double a,@PathVariable double b) {
        return new Aprimorar(String.format("%.2f e %.2f",a,b),
                "soma",
                a + b);
    }
    
    @GetMapping("/subtrair/{a}/{b}")
    public Aprimorar subtrair(@PathVariable double a,@PathVariable double b) {
        return new Aprimorar(String.format("%.2f e %.2f",a,b),
                "subtração",
                a - b);
    }
    
    @GetMapping("/dividir/{a}/{b}")
    public Aprimorar dividir(@PathVariable double a,@PathVariable double b) {
        
        if( b == 0) {
            throw new IllegalArgumentException("Nao pode dividir por 0");
        }
        
        return new Aprimorar(String.format("%.2f e %.2f",a,b),
                "divisão",
                a / b);
    }
    
    @GetMapping("/multiplicar/{a}/{b}")
    public Aprimorar multiplicar(@PathVariable double a,@PathVariable double b) {
        return new Aprimorar(String.format("%.2f e %.2f",a,b),
                "multiplicação",
                a * b);
    }
}
