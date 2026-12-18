package edu.repository;

import edu.model.Prisoner;

import java.util.Optional;

public class PrisonerRepository extends BaseRepository <Prisoner> {

    public static final String COLLECTION_NAME = "prisoners";

    public PrisonerRepository() {
        super(COLLECTION_NAME, Prisoner.class);
    }

    public Optional<Prisoner> findByPrisonerId (String id){
        return findOneByField("prisonerId", id);
    }
}
