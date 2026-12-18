package edu.service;

import edu.model.Crime;
import edu.model.CrimeType;
import edu.repository.CrimeRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Updates.*;

public class CrimeService {

    private final CrimeRepository crimeRepository;

    public CrimeService() {
        this.crimeRepository = new CrimeRepository();
    }

    public Crime addCrime(Crime crime) {
        crimeRepository.save(crime);
        return crime;
    }

    public List<Crime> getAllCrimes() {
        return crimeRepository.findAll();
    }

    public Optional<Crime> getCrimeByObjectId(ObjectId id) {
        return crimeRepository.findById(id);
    }

    public Optional<Crime> getCrimeByAppId(String crimeId) {
        return crimeRepository.findOneByField("crimeId", crimeId);
    }

    public List<Crime> getCrimesByType(CrimeType type) {
        return crimeRepository.findByField("type", type);
    }

    public boolean updateCrime(Crime crime) {
        if (crime.getId() == null) {
            return false;
        }

        crimeRepository.update(
                crime.getId(),
                combine(
                        set("crimeId", crime.getCrimeId()),
                        set("title", crime.getTitle()),
                        set("type", crime.getType()),
                        set("location", crime.getLocation()),
                        set("date", crime.getDate()),
                        set("status", crime.getStatus()),
                        set("xCoordinate", crime.getXCoordinate()),
                        set("yCoordinate", crime.getYCoordinate())
                )
        );

        return true;
    }

    public boolean deleteCrime(ObjectId id) {
        if (crimeRepository.findById(id).isPresent()) {
            crimeRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public boolean deleteCrimeByAppId(String crimeId) {
        Optional<Crime> crime = crimeRepository.findOneByField("crimeId", crimeId);

        if (crime.isPresent()) {
            crimeRepository.deleteById(crime.get().getId());
            return true;
        }

        return false;
    }
}
