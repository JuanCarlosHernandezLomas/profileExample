
package com.example.demo.service;
import com.example.demo.config.SecretsProps;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.util.Enumeration;
@Service
@Profile("prod")
public class JksSecretLoader implements SecretLoader {
    private final SecretsProps props;
    public JksSecretLoader(SecretsProps props) {
        this.props = props;
    }
    @Override
    public String load() throws Exception {
        Path p = Path.of(props.getJksPath());
        if (!Files.exists(p)) {
            return "[PROD] No existe el JKS en: " + p.toAbsolutePath();
        }
        String envName = props.getJksPasswordEnv();
        String pwd = System.getenv(envName);
        if (pwd == null || pwd.isBlank()) {
            return "[PROD] Falta la variable de entorno: " + envName;
        }
        KeyStore ks = KeyStore.getInstance("JKS");
        try (FileInputStream fis = new FileInputStream(p.toFile())) {
            ks.load(fis, pwd.toCharArray());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[PROD] JKS cargado OK desde: ").append(p.toAbsolutePath()).append("\n");
        sb.append("Aliases:\n");
        Enumeration<String> aliases = ks.aliases();
        while (aliases.hasMoreElements()) {
            String a = aliases.nextElement();
            sb.append("- ").append(a).append(" (")
              .append(ks.isKeyEntry(a) ? "KEY" : "CERT")
              .append(")\n");
        }
        return sb.toString();
    }
}
