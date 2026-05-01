package com.example.lms.Service;
import com.example.lms.Model.Reward;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class RewordService {
    ArrayList<Reward> rewards = new ArrayList<>();

    //get - done
    public ArrayList<Reward> getReward(){
        return rewards;
    }

    //add -done
    public void addReward(Reward reward) {
        rewards.add(reward);
    }

    //update - done
    public boolean updateReward(String id, Reward reward) {
        for (int i = 0; i < rewards.size(); i++) {
            if (rewards.get(i).getId().equalsIgnoreCase(id)) {
                rewards.set(i, reward);
                return true;
            }
        }
        return false;
    }

    //delete -done
    public boolean deleteReward(String id) {
        for (int i = 0; i < rewards.size(); i++) {
            if (rewards.get(i).getId().equalsIgnoreCase(id)) {
                rewards.remove(i);
                return true;
            }
        }
        return false;
    }

    //get reward by mentor
    public ArrayList<Reward> getByMentor(String mentorId){
        ArrayList<Reward> byMentor = new ArrayList<>();
        for(Reward r : rewards){
            if(r.getMentorId().equalsIgnoreCase(mentorId)){
                byMentor.add(r);
            }
        }
        return byMentor;
    }
//by hours
public ArrayList<Reward> getByHours(int totalHours){
    ArrayList<Reward> byHours = new ArrayList<>();
    for(Reward r : rewards){
        if(r.getTotalHours() >= totalHours){
            byHours.add(r);
        }
    }
    return byHours;
}
// by amount

public ArrayList<Reward> byAmount(double rewardAmount){
    ArrayList<Reward> amount = new ArrayList<>();

    for(Reward r : rewards){
        if(r.getRewardAmount() >= rewardAmount){
            amount.add(r);
        }
    }
    return amount;
}
//by one mentor
public double totalRewardByMentor(String mentorId){
    double total = 0;
    for(Reward r : rewards){
        if(r.getMentorId().equalsIgnoreCase(mentorId)){
            total += r.getRewardAmount();
        }
    }
    return total;
}

}
