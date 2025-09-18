package app;

import config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.ArtistService;

public class App {
    public static void main(String[] args) {
//        ArtistService artistService = new ArtistService();
//        artistService.getAllArtists();
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {
            ArtistService s = context.getBean(ArtistService.class);
            s.getAllArtists();
        }
    }
}
