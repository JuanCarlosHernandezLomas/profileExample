
package com.example.demo.service;
import org.springframework.stereotype.Service;
@Service
public class SecretService {
    private final SecretLoader loader;
    public SecretService(SecretLoader loader) {
        this.loader = loader;
    }
    public String test() throws Exception {
        return loader.load();
    }
}
