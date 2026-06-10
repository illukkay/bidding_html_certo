/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bidding.system.frontend.bidding_frontend.controller;

import com.bidding.system.frontend.bidding_frontend.model.EditalDTO;
import com.bidding.system.frontend.bidding_frontend.model.LanceDTO;
import com.bidding.system.frontend.bidding_frontend.model.UserDTO;
import com.bidding.system.frontend.bidding_frontend.model.UserRequestDTO;
import java.util.List;
import com.bidding.system.frontend.bidding_frontend.service.AuthRestClientService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author Aluno
 */
@Controller
public class AuthController {
     @Autowired
     private AuthRestClientService restService;

    @GetMapping("/")
    public String home(HttpSession session) {
        return "index";
    }
    
    @GetMapping("/login")
    public String login(Model model) {
        UserRequestDTO credenciais = new UserRequestDTO();
        model.addAttribute("credenciais", credenciais);
        return "login";
    }
   
    @PostMapping("/logar")
    public String logar(@ModelAttribute UserRequestDTO credenciais, HttpSession session) {
        String token = restService.logar(credenciais);
        session.setAttribute("token", token);
        return "redirect:/";
    }
    
    @GetMapping("/registro")
    public String registro(Model model) {
        UserDTO user = new UserDTO();
        model.addAttribute("user", user);
        return "registro";
    }
    
    @PostMapping("/registrar")
    public String mandarRegistro(@ModelAttribute UserDTO user) {
        restService.registrar(user);
        return "redirect:/login";
    }

    @GetMapping("/editais")
    public String editais(HttpSession session, Model model) {
        String token = (String) session.getAttribute("token");
        List<EditalDTO> editais = restService.listarEditais(token);
        model.addAttribute("editais", editais);
        return "editais";
    }

    @GetMapping("/novoEdital")
    public String novoEditalForm(Model model) {
        EditalDTO editalBean = new EditalDTO();
        model.addAttribute("editalBean", editalBean);
        return "novo edital";
    }

    @PostMapping("/novoEdital")
    public String criarEdital(@ModelAttribute EditalDTO editalBean, HttpSession session) {
        String token = (String) session.getAttribute("token");
        restService.criarEdital(editalBean, token);
        return "redirect:/editais";
    }

    @GetMapping("/lance/{id}")
    public String lanceForm(@PathVariable Long id, Model model) {
        LanceDTO lancesBean = new LanceDTO();
        model.addAttribute("lancesBean", lancesBean);
        model.addAttribute("id", id);
        return "lance";
    }

    @PostMapping("/lance/{id}")
    public String criarLance(@PathVariable Long id, @ModelAttribute LanceDTO lancesBean, HttpSession session) {
        String token = (String) session.getAttribute("token");
        restService.criarLance(id, lancesBean, token);
        return "redirect:/editais";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
