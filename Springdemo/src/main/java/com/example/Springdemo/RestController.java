/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Springdemo;

import com.example.domain.individuo;
import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


/**
 *
 * @author ferlo
 */
@Controller
@Slf4j
public class RestController {
    
    
    
    @GetMapping("/")
    
    public String comenzar(Model model){
        
      // Arreglo de ejemplo
      int[] arr = { 9, 4, 3, 8, 10, 2, 5 };

        // Aplicar Heap Sort
        HeapSort.heapSort(arr);
        
        model.addAttribute("arreglo", Arrays.toString(arr));


        String saludo = "Hola desde una variable";
        model.addAttribute("saludo", saludo); //El segundo es la variable y el primero el identificador de HTML
        
        individuo i = new individuo();
        
        i.setNombre("Fernando");
        i.setApellido("Lopez");
        i.setTelefono("123-456-7890");
        i.setEmail("fer.lolololo@gmail.com");
        i.setEdad("21");
        model.addAttribute("Individuo", i);
        
        
        log.info("Comenzo el servidor");
        return "indice";
        
    }

    
    
    
}
