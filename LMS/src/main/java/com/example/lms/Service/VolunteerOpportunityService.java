package com.example.lms.Service;

import com.example.lms.Model.VolunteerOpportunity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class VolunteerOpportunityService {
    ArrayList<VolunteerOpportunity> volunteerOpportunities = new ArrayList<>();

    //get - done
    public ArrayList<VolunteerOpportunity> getVolunteerOpportunities() {
        return volunteerOpportunities;
    }

    //add -done
    public void addVolunteerOpportunities(VolunteerOpportunity volunteerOpportunity) {
        volunteerOpportunities.add(volunteerOpportunity);
    }

    //update - done
    public boolean updateVolunteerOpportunities(String id, VolunteerOpportunity volunteerOpportunity) {
        for (int i = 0; i < volunteerOpportunities.size(); i++) {
            if (volunteerOpportunities.get(i).getId().equalsIgnoreCase(id)) {
                volunteerOpportunities.set(i, volunteerOpportunity);
                return true;
            }
        }
        return false;
    }

    //delete -done
    public boolean deletedVolunteerOpportunities(String id) {
        for (int i = 0; i < volunteerOpportunities.size(); i++) {
            if (volunteerOpportunities.get(i).getId().equalsIgnoreCase(id)) {
                volunteerOpportunities.remove(i);
                return true;
            }
        }
        return false;
    }

    //get close
    public ArrayList<VolunteerOpportunity> getClosed() {
        ArrayList<VolunteerOpportunity> close = new ArrayList<>();
        for (VolunteerOpportunity v : volunteerOpportunities) {
            if (!v.isOpen()) {
                close.add(v);
            }
        }
        return close;
    }

    // get open opportunity
    public ArrayList<VolunteerOpportunity> getOpen() {
        ArrayList<VolunteerOpportunity> open = new ArrayList<>();
        for (VolunteerOpportunity v : volunteerOpportunities) {
            if (v.isOpen()) {
                open.add(v);
            }
        }
        return open;
    }

    // get opportunity by montorid
    public ArrayList<VolunteerOpportunity> byMentor(String mentorId) {
        ArrayList<VolunteerOpportunity> byId = new ArrayList<>();
        for (VolunteerOpportunity v : volunteerOpportunities) {
            if (v.getMentorId().equalsIgnoreCase(mentorId)) {
                byId.add(v);
            }
        }
        return byId;
    }

    //get by hours
    public ArrayList<VolunteerOpportunity> byHours(int reqiredHours) {
        ArrayList<VolunteerOpportunity> bhours = new ArrayList<>();
        for (VolunteerOpportunity v : volunteerOpportunities) {
            if (v.getReqiredHours() >= reqiredHours) {
                bhours.add(v);
            }
        }
        return bhours;
    }


}

