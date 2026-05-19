package com.ty.Gym_Management.Memberr.membershipPlan;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/MembershipPlan")
public class planController {
	
	@Autowired
	planRepositories pr;
	
	@PostMapping("/add")
	public String addPlan(@RequestBody MembershipPlan me) {
		pr.save(me);
		return " PLAN ADDED SUCCESSFULLY ";
	}
	
	@DeleteMapping("/deleteById/{id}")
	public String deletePlanById(@RequestBody MembershipPlan me,@PathVariable int id) {
		pr.delete(me);
		return " PLAN WAS DELETED SUCCESSFULLY ";	
	}
	
	@GetMapping("/ShowAll")
	public List<MembershipPlan> ShowAll(){
		return pr.findAll();
		
	}

}
