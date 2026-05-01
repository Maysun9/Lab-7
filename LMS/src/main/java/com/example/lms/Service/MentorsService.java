package com.example.lms.Service;

import com.example.lms.Model.Mentors;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MentorsService {
    ArrayList<Mentors> mentorslist = new ArrayList<>();

    //get - done
    public ArrayList<Mentors> getmentors() {
        return mentorslist;
    }
//add -done
    public void addMentros(Mentors mentors){
        mentorslist.add(mentors);
    }

    //update -done
    public boolean updateMentors(String id, Mentors mentors) {
        for (int i = 0; i < mentorslist.size(); i++) {
            if (mentorslist.get(i).getId().equalsIgnoreCase(id)) {
                mentorslist.set(i, mentors);
                return true;
            }
        }
        return false;

    }
    //delete -done
    public boolean deletedMentors(String id) {
        for (int i = 0; i < mentorslist.size(); i++) {
            if (mentorslist.get(i).getId().equalsIgnoreCase(id)) {
                mentorslist.remove(i);
                return true;
            }
        }
        return false;
    }

    //get by total hours -done
    public ArrayList<Mentors> byTotalHours(double hours) {
        ArrayList<Mentors> byTHours = new ArrayList<>();
        for (Mentors mentors : mentorslist) {
            if (mentors.getHours()== hours) {
                byTHours.add(mentors);
            }
        }
        return byTHours;
    }

    //get by money -done
    public ArrayList<Mentors> byMoney(double money) {
        ArrayList<Mentors> byMoney = new ArrayList<>();
        for (Mentors mentors : mentorslist) {
            if (mentors.getMoney() >= money) {
                byMoney.add(mentors);
            }
        }
        return byMoney;
    }




}