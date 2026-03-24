package co.edu.escuelaing.proxy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.edu.escuelaing.proxy.service.ProxyService;

@RestController
@RequestMapping("/proxy")
public class ProxyController {
    private ProxyService service;
    public ProxyController(ProxyService service){
        this.service = service;
    }
    
    @GetMapping("/fibwin")
    public String proxyq(@RequestParam("number") int number) throws Exception{
        return service.callMathService(number);
    }
}
    