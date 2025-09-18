package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import service.ArtistService;

@Configuration
public class AppConfig {
    @Bean
    public ArtistService artistService(){
        return new ArtistService();
    }

}
