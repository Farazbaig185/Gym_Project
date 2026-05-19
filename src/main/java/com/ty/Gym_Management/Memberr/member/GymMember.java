package com.ty.Gym_Management.Memberr.member;

import java.time.LocalDate;

import com.ty.Gym_Management.Memberr.membershipPlan.MembershipPlan;
import com.ty.Gym_Management.Memberr.trainer.Trainer;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class GymMember {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private int age;

    private String gender;

    private String phone;

    private String email;

    private String address;

    private LocalDate joiningDate;

    private LocalDate expiryDate;
    
    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private Trainer trainer;
    
    @ManyToOne
    @JoinColumn(name="Plan_id")
    private MembershipPlan msp;


    
	
	

}
