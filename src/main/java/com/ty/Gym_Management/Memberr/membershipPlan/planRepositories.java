package com.ty.Gym_Management.Memberr.membershipPlan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface planRepositories extends JpaRepository<MembershipPlan, Integer>{

}
