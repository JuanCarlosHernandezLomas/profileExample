
package com.example.demo.service;
import com.example.demo.config.SecretsProps;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import java.nio.file.Files;
import java.nio.file.Path;
@Service
@Profile("local")
public class TxtSecretLoader implements SecretLoader {
    private final SecretsProps props;
    public TxtSecretLoader(SecretsProps props) {
        this.props = props;
    }
    @Override
    public String load() throws Exception {
        Path p = Path.of(props.getTxtPath());
        if (!Files.exists(p)) {
            return "[LOCAL] No existe el TXT en: " + p.toAbsolutePath();
        }
        String content = Files.readString(p);
        return "[LOCAL] TXT leído OK desde: " + p.toAbsolutePath() + "\nContenido:\n" + content;
    }
}
