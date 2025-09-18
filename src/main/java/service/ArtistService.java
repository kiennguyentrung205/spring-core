package service;

import repositories.ArtistRepository;

public class ArtistService {
    private ArtistRepository artistRepository = new ArtistRepository();

    public void getAllArtists() {
        System.out.println("Artist service called: get all artists");
        artistRepository.getAll();
    }
}
