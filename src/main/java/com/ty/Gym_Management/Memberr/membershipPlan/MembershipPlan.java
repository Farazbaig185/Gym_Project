package com.ty.Gym_Management.Memberr.membershipPlan;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class MembershipPlan {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int mid;
	
	private String planName;

    private int durationInMonths;

    private double price;
	
	

}
