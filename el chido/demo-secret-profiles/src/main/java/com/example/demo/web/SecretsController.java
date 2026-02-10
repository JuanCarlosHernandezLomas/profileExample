
package com.example.demo.web;
import com.example.demo.service.SecretService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class SecretsController {
    private final SecretService secretService;
    public SecretsController(SecretService secretService) {
        this.secretService = secretService;
    }
    @GetMapping("/secrets/test")
    public String test() throws Exception {
        return secretService.test();
    }
}
