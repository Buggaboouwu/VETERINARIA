package com.Veterinaria.FeignConfig;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Veterinaria.DTOs.ClienteDTO;

@FeignClient(name = "Cliente", url = "http://localhost:8002")
public interface ClienteFeignConfig {

	 @GetMapping("/cliente/veterinaria/{veterinariaId}")
	    public List<ClienteDTO> listarPorVeterinaria(@PathVariable Integer veterinariaId);

}
