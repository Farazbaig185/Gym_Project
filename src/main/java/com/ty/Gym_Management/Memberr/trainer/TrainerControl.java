package com.ty.Gym_Management.Memberr.trainer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ty.Gym_Management.Memberr.member.GymMember;
import com.ty.Gym_Management.Memberr.member.repositories;


@RestController
@RequestMapping("/Trainer")
public class TrainerControl {

    @Autowired
    TrainerRepo tr;

    @Autowired
    repositories re;
    
    
    
    @PostMapping("/addTrainer")
    public String addTrainer(@RequestBody Trainer t) {
        tr.save(t);
        return "Trainer inserted";
    }
    
    
    

    @PutMapping("/assignTrainer/{id}/{trainerId}")
    public String assignTrainer(@PathVariable int id, @PathVariable int trainerId) {

        GymMember member = re.findById(id).orElse(null);
        Trainer trainer = tr.findById(trainerId).orElse(null);

        if(member == null) {
            return "Member not found";
        }
        if(trainer == null) {
            return "Trainer not found";
        }

        member.setTrainer(trainer);
        re.save(member);

        return "Trainer assigned successfully";
    }
}
