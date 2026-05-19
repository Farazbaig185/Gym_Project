package com.ty.Gym_Management.Memberr.member;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repositories extends JpaRepository<GymMember, Integer>{
	

}
