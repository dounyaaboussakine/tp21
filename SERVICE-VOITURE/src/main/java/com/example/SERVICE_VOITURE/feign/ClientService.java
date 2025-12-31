package com.example.SERVICE_VOITURE.feign;

import com.example.SERVICE_VOITURE.model.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="CLIENT-SERVICE", url="http://localhost:8888/CLIENT-SERVICE")
public interface ClientService {

    @GetMapping("/client/{id}")
    Client clientById(@PathVariable("id") Long id);

    @GetMapping("/clients/health")
    String healthCheck();
}
