/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.escuelaing.math;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author david.sarria-a
 */
@RestController
public class MathController {
    
    private final MathService mathService;
    
    public MathController(MathService mathService){
        this.mathService = mathService;
    }
    
    @GetMapping("/fibwin")
    public int fibo(@RequestParam int number){
        return number;
    }
    
    @PostMapping
    public ResponseEntity<Map<String,String>> hola(@RequestBody Enter request) throws Exception{
        ResponseEntity<Map<String, String>>result = null;
        try{
            result = mathService.fibwin(request.getNumber());
        }catch(Exception e){
            
        }
        
        return result;
    }
}
