package com.example.lms.Service;
import com.example.lms.Model.Participation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ParticipationService {
    ArrayList<Participation> participations = new ArrayList<>();

    //get - done
    public ArrayList<Participation> getParticipations(){
        return participations;
    }

    //add -done
    public void addParticipation(Participation participation) {
        participations.add(participation);
    }

    //update - done
    public boolean updateParticipation(String id, Participation participation) {
        for (int i = 0; i < participations.size(); i++) {
            if (participations.get(i).getId().equalsIgnoreCase(id)) {
                participations.set(i, participation);
                return true;
            }
        }
        return false;
    }

//delete -done
public boolean deletedParticipation(String id) {
    for (int i = 0; i < participations.size(); i++) {
        if (participations.get(i).getId().equalsIgnoreCase(id)) {
            participations.remove(i);
            return true;
        }
    }
    return false;
}

//get particaption completed -done
public ArrayList<Participation> getCompleted(boolean isCompleted){
    ArrayList<Participation> completed = new ArrayList<>();
    for(Participation p : participations){
        if(p.isCompleted()){
            completed.add(p);
        }
    }
    return completed;
}

//get  particiaption not completed - done
public ArrayList<Participation> NotCompleted(){
    ArrayList<Participation> noCompleted = new ArrayList<>();

    for(Participation p : participations){
        if(!p.isCompleted()){
            noCompleted.add(p);
        }
    }
    return noCompleted;
}

//fillter by hours - done
public ArrayList<Participation> byHours(int completedHours){
    ArrayList<Participation> byHours = new ArrayList<>();
    for(Participation p : participations){
        if(p.getCompletedHours() >= completedHours){
            byHours.add(p);
        }
    }
    return byHours;
}
//get by studentId - done
public ArrayList<Participation> byStudent(String studentId){
    ArrayList<Participation> byId = new ArrayList<>();
    for(Participation p : participations){
        if(p.getStudentId().equalsIgnoreCase(studentId)){
            byId.add(p);
        }
    }
    return byId;
}








}
