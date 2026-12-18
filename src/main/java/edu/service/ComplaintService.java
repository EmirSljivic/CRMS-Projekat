package edu.service;

import edu.model.Complaint;
import edu.repository.ComplaintRepository;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;

import static com.mongodb.client.model.Updates.*;

public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService() {
        this.complaintRepository = new ComplaintRepository();
    }

    public void addComplaint(Complaint complaint) {
        complaintRepository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Optional<Complaint> getComplaintById(ObjectId id) {
        return complaintRepository.findById(id);
    }

    public List<Complaint> getComplaintsByReporter(String reporter) {
        return complaintRepository.findByField("reportedBy", reporter);
    }

    public boolean updateComplaint(Complaint complaint) {
        if (complaint.getId() == null) {
            return false;
        }

        complaintRepository.update(
                complaint.getId(),
                combine(
                        set("title", complaint.getTitle()),
                        set("category", complaint.getCategory()),
                        set("location", complaint.getLocation()),
                        set("date", complaint.getDate()),
                        set("status", complaint.getStatus()),
                        set("description", complaint.getDescription()),
                        set("reportedBy", complaint.getReportedBy())
                )
        );

        return true;
    }

    public boolean deleteComplaint(ObjectId id) {
        if (complaintRepository.findById(id).isPresent()) {
            complaintRepository.deleteById(id);
            return true;
        }

        return false;
    }
}
