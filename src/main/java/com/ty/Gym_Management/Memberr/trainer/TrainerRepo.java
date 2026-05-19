package com.ty.Gym_Management.Memberr.trainer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TrainerRepo extends JpaRepository<Trainer, Integer> {

}
