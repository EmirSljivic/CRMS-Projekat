package edu.service;

import edu.model.CriminalRecord;
import edu.repository.CriminalRecordRepository;
import org.bson.types.ObjectId;
import java.util.UUID;

import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Updates.*;

public class CriminalRecordService {

    private final CriminalRecordRepository criminalRecordRepository;

    public CriminalRecordService() {
        this.criminalRecordRepository = new CriminalRecordRepository();
    }

    public CriminalRecord addRecord(CriminalRecord record) {
        record.setRecordId("CR-" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        criminalRecordRepository.save(record);
        return record;
    }

    public List<CriminalRecord> getAllRecords() {
        return criminalRecordRepository.findAll();
    }

    public Optional<CriminalRecord> findRecordByAppId(String recordId) {
        return criminalRecordRepository.findByRecordId(recordId);
    }

    public Optional<CriminalRecord> findRecordByObjectId(ObjectId id) {
        return criminalRecordRepository.findById(id);
    }

    public boolean updateRecord(CriminalRecord record) {
        if (record.getId() == null) {
            return false;
        }

        criminalRecordRepository.update(
                record.getId(),
                combine(
                        set("recordId", record.getRecordId()),
                        set("name", record.getName()),
                        set("crime", record.getCrime()),
                        set("sentenceYears", record.getSentenceYears()),
                        set("gender", record.getGender()),
                        set("nationality", record.getNationality()),
                        set("bailStatus", record.getBailStatus()),
                        set("jailTerm", record.getJailTerm())
                )
        );

        return true;
    }

    public boolean deleteRecord(ObjectId id) {
        if (criminalRecordRepository.findById(id).isPresent()) {
            criminalRecordRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public boolean deleteRecordByAppId(String recordId) {
        Optional<CriminalRecord> record =
                criminalRecordRepository.findByRecordId(recordId);

        if (record.isPresent()) {
            criminalRecordRepository.deleteById(record.get().getId());
            return true;
        }

        return false;
    }
}
