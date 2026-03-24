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
        List<Integer> list = fib(number);
        List<Integer> ventan = ventana(list);
        response.put("operation","Fibonacci con ventana K=3");
        response.put("input", String.valueOf(number));
        response.put("output", list.toString() + "|" + ventan.toString());
        
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    
    private List<Integer> fib (int n) throws Exception{
        List<Integer> lista = new ArrayList<>();
        lista.add(0);
        lista.add(1);
        if(n>=2){
            int i = 0;
            while(i <n-1){
                int fib = lista.get(i) + lista.get(i+1);
                lista.add(fib);
                i++;
            }
        }else{
            throw new Exception("n tiene que ser mayor a 2");
        }
        return lista;
    }
    
    private List<Integer> ventana (List<Integer> list){
        System.out.println("Iniicpo");
        List<Integer> result = new ArrayList<>();
        int sum = 0;

        for (int i = 0; i < list.size() - 2; i++) {
            for (int j = i; j < i + 3; j++) {
                sum += list.get(j);
            }

            result.add(sum);
            sum = 0;
        }
        return result;
    }
    
}
