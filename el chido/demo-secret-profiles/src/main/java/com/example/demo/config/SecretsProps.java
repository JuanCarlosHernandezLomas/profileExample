
package com.example.demo.config;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix = "app.secrets")
public class SecretsProps {
    private String txtPath;
    private String jksPath;
    private String jksPasswordEnv;
    public String getTxtPath() { return txtPath; }
    public void setTxtPath(String txtPath) { this.txtPath = txtPath; }
    public String getJksPath() { return jksPath; }
    public void setJksPath(String jksPath) { this.jksPath = jksPath; }
    public String getJksPasswordEnv() { return jksPasswordEnv; }
    public void setJksPasswordEnv(String jksPasswordEnv) { this.jksPasswordEnv = jksPasswordEnv; }
}
