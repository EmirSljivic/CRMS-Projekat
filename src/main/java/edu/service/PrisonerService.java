package edu.service;

import edu.model.Prisoner;
import edu.repository.PrisonerRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Updates.*;

public class PrisonerService {

    private final PrisonerRepository prisonerRepository;

    public PrisonerService() {
        this.prisonerRepository = new PrisonerRepository();
    }

    public void addPrisoner(Prisoner prisoner) {
        prisonerRepository.save(prisoner);
    }

    public List<Prisoner> getAllPrisoners() {
        return prisonerRepository.findAll();
    }

    public Optional<Prisoner> getPrisonerByObjectId(ObjectId id) {
        return prisonerRepository.findById(id);
    }

    public Optional<Prisoner> getPrisonerByAppId(String prisonerId) {
        return prisonerRepository.findOneByField("prisonerId", prisonerId);
    }

    public List<Prisoner> getPrisonersByCriminalRecordId(ObjectId criminalRecordId) {
        return prisonerRepository.findByField("criminalRecordId", criminalRecordId);
    }

    public List<Prisoner> getPrisonersByChargeSheetId(ObjectId chargeSheetId) {
        return prisonerRepository.findByField("chargeSheetId", chargeSheetId);
    }

    public boolean updatePrisoner(Prisoner prisoner) {
        if (prisoner.getId() == null) {
            return false;
        }

        prisonerRepository.update(
                prisoner.getId(),
                combine(
                        set("prisonerId", prisoner.getPrisonerId()),
                        set("name", prisoner.getName()),
                        set("criminalRecordId", prisoner.getCriminalRecordId()),
                        set("chargeSheetId", prisoner.getChargeSheetId()),
                        set("crime", prisoner.getCrime()),
                        set("prison", prisoner.getPrison()),
                        set("sentence", prisoner.getSentence()),
                        set("status", prisoner.getStatus()),
                        set("dateIncarcerated", prisoner.getDateIncarcerated()),
                        set("addedBy", prisoner.getAddedBy())
                )
        );

        return true;
    }

    public boolean deletePrisoner(ObjectId id) {
        if (prisonerRepository.findById(id).isPresent()) {
            prisonerRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public boolean deletePrisonerByAppId(String prisonerId) {
        Optional<Prisoner> prisoner =
                prisonerRepository.findOneByField("prisonerId", prisonerId);

        if (prisoner.isPresent()) {
            prisonerRepository.deleteById(prisoner.get().getId());
            return true;
        }

        return false;
    }
}
