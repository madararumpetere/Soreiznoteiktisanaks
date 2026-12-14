package com.example.demo;

import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import java.util.ArrayList;


@Controller
public class MainController {
    
    @GetMapping("/")
    public String index() {
        return "sakums";
    }

    @GetMapping("/kalkulators")
    public String kalkulators() {
        return "kalkulators";
    }
    
    
    @GetMapping("/Parbaudesdarbs")
    public String parbaudesdarbs() {
        return "Parbaudesdarbs";
    
    
    }

    @PostMapping("/grozs")
   ArrayList<String> produkti = new ArrayList<String>();
    produkti.add("@RequestParam("PINGVINKUKA") String PINGVINKUKA);
    produkti.add("@RequestParam("DZERIENS") String DZERIENS);
    produkti.add("@RequestParam("PELMENIS") String PELMENIS);
    produkti.add("@RequestParam("SNABIS") String SNABIS);
    System.out.println(produkti);
    {
    double cena = 0.0;
    if (PINGVINKUKA != null) {
        cena += 12.0;
    }
    if (DZERIENS != null) {
        cena += 0.67;
    }
    if (PELMENIS != null) {
        cena += 10.0;
    }
    if (SNABIS != null) {
        cena += 5.0;
    }

    if (cena > 20.0) {
        return "nebus";
    }
    model.addAttribute("galaCena", cena);
    return "grozs";
    }
    
    
    
   /* @PostMapping("/kalkulators")
    public String postCalc(
            @RequestParam("pirmaisSkaitlis") Double pirmaisSkaitlis,
            @RequestParam("otraisSkaitlis") Double otraisSkaitlis,
            @RequestParam("darbiba") String darbiba,
            Model model) {


        String rezultats = "noklusējuma vērtība";
        switch (darbiba) {
            case "/":
                if(otraisSkaitlis != 0) {
                    rezultats = String.valueOf(pirmaisSkaitlis / otraisSkaitlis);
                } else {
                    rezultats = "Dalīt ar 0 nedrīkst!!!";
                }
                break;
            case "*":
                rezultats = String.valueOf(pirmaisSkaitlis * otraisSkaitlis);
                break;
            case "+":
                rezultats = String.valueOf(pirmaisSkaitlis + otraisSkaitlis);
                break;
            case "-":
                rezultats = String.valueOf(pirmaisSkaitlis - otraisSkaitlis);
                break;
            default:
                rezultats = "Rezultātu aprēķināt neizdevās";
                break;
        }
        model.addAttribute("result", rezultats);
        return "kalkulators2";  */
    }

