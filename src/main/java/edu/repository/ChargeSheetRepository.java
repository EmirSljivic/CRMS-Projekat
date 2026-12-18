package edu.repository;

import edu.model.ChargeSheet;

import java.util.Optional;

public class ChargeSheetRepository extends BaseRepository <ChargeSheet> {

    public static final String COLLECTION_NAME = "charge_sheets";

    public ChargeSheetRepository() {
        super(COLLECTION_NAME, ChargeSheet.class);
    }

    public Optional<ChargeSheet> findByCaseNumber (String number) {
        return findOneByField("caseNumber", number);
    }
}
