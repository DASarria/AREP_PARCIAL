/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.escuelaing.math;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

/**
 *
 * @author david.sarria-a
 */
@Service
public class MathService {
    
    public ResponseEntity<Map<String,String>> fibwin(int number) throws Exception{
        HashMap<String, String> response = new HashMap<>();
        List<String> list = fib(number);
        //List<String> ventana = ventana(list);
        //System.out.println(ventana);
        response.put("operation","Fibonacci con ventana K=3");
        response.put("input", String.valueOf(number));
        //response.put("output", list.toString() + "|" + ventana.toString());
        response.put("output", list.toString());
        
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    
    private List<String> fib (int n) throws Exception{
        List<String> lista = new ArrayList<>();
        lista.add(String.valueOf(0));
        lista.add(String.valueOf(1));
        if(n>=2){
            int i = 0;
            while(i <n-1){
                int fib = Integer.valueOf(lista.get(i)) + Integer.valueOf(lista.get(i+1));
                lista.add(String.valueOf(fib));
                i++;
            }
        }else{
            throw new Exception("n tiene que ser mayor a 2");
        }
        return lista;
    }
    
    private List<String> ventana (List list){
        List<String> result = new ArrayList<>();
        //if(list.size() > 3){
            int i = 0;
            while(i < list.size()-2 ){
                int resultado = Integer.valueOf(result.get(i)) + Integer.valueOf(result.get(i+2));
                result.add(String.valueOf(resultado));
                i++;
            }
        //}
        return result;
    }
    
}
