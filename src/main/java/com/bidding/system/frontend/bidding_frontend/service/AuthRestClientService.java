/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bidding.system.frontend.bidding_frontend.service;

import com.bidding.system.frontend.bidding_frontend.model.EditalDTO;
import com.bidding.system.frontend.bidding_frontend.model.LanceDTO;
import com.bidding.system.frontend.bidding_frontend.model.UserDTO;
import com.bidding.system.frontend.bidding_frontend.model.UserRequestDTO;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

/**
 *
 * @author Aluno
 */
@Service
public class AuthRestClientService {

    private final RestClient restClient;
    public AuthRestClientService() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:9000/api")
                .build();
    }

    public String logar(UserRequestDTO user) {
        return restClient.post().uri("/autenticar/logar").body(user).retrieve().body(String.class);
    }
    
    public void registrar(UserDTO user) {
        user.setRole("FORNECEDOR");
        String retorno = restClient.post().uri("/autenticar/registrar").body(user).retrieve().body(String.class);
    }

    public List<EditalDTO> listarEditais(String token) {
        EditalDTO[] editais = restClient.get().uri("/editais").header("Authorization", "Bearer " + token).retrieve().body(EditalDTO[].class);
        return Arrays.asList(editais);
    }

    public void criarEdital(EditalDTO edital, String token) {
        restClient.post().uri("/editais/criar").header("Authorization", "Bearer " + token).body(edital).retrieve().body(String.class);
    }

    public void criarLance(Long idEdital, LanceDTO lance, String token) {
        restClient.post().uri("/editais/{id}/lances", idEdital).header("Authorization", "Bearer " + token).body(lance).retrieve().body(String.class);
    }
}
