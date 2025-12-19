package rnd.dev.starmw.configuration;


import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@Getter
public class PropertiesConfiguration {

    @Value("${app.username}")
    private String username;

    @Value("${app.password}")
    private String password;

}
