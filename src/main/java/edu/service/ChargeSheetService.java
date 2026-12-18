package edu.service;

import edu.model.ChargeSheet;
import edu.repository.ChargeSheetRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Updates.*;

public class ChargeSheetService {

    private final ChargeSheetRepository chargeSheetRepository;

    public ChargeSheetService() {
        this.chargeSheetRepository = new ChargeSheetRepository();
    }

    public void addChargeSheet(ChargeSheet chargeSheet) {
        chargeSheetRepository.save(chargeSheet);
    }

    public List<ChargeSheet> getAllChargeSheets() {
        return chargeSheetRepository.findAll();
    }

    public Optional<ChargeSheet> getChargeSheetByObjectId(ObjectId id) {
        return chargeSheetRepository.findById(id);
    }

    public Optional<ChargeSheet> getChargeSheetByCaseNumber(String caseNumber) {
        return chargeSheetRepository.findOneByField("caseNumber", caseNumber);
    }

    public List<ChargeSheet> getChargeSheetsByCriminalRecordId(ObjectId criminalRecordId) {
        return chargeSheetRepository.findByField("criminalRecordId", criminalRecordId);
    }

    public boolean updateChargeSheet(ChargeSheet chargeSheet) {
        if (chargeSheet.getId() == null) {
            return false;
        }

        chargeSheetRepository.update(
                chargeSheet.getId(),
                combine(
                        set("caseNumber", chargeSheet.getCaseNumber()),
                        set("criminalRecordId", chargeSheet.getCriminalRecordId()),
                        set("criminalName", chargeSheet.getCriminalName()),
                        set("crimeTitle", chargeSheet.getCrimeTitle()),
                        set("charges", chargeSheet.getCharges()),
                        set("dateFiled", chargeSheet.getDateFiled()),
                        set("status", chargeSheet.getStatus()),
                        set("filedBy", chargeSheet.getFiledBy())
                )
        );

        return true;
    }

    public boolean deleteChargeSheet(ObjectId id) {
        if (chargeSheetRepository.findById(id).isPresent()) {
            chargeSheetRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public boolean deleteChargeSheetByCaseNumber(String caseNumber) {
        Optional<ChargeSheet> chargeSheet =
                chargeSheetRepository.findOneByField("caseNumber", caseNumber);

        if (chargeSheet.isPresent()) {
            chargeSheetRepository.deleteById(chargeSheet.get().getId());
            return true;
        }

        return false;
    }
}
