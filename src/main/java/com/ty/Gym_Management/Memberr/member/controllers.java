package com.ty.Gym_Management.Memberr.member;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ty.Gym_Management.Memberr.membershipPlan.MembershipPlan;
import com.ty.Gym_Management.Memberr.membershipPlan.planRepositories;

@RestController
@RequestMapping("/GymManagement")
public class controllers {
	
	@Autowired
	repositories repo;
	
	@Autowired
	planRepositories pr;
	
	
	///////    MEMBER ADD HONGe
	@PostMapping("/members")
	public GymMember addMember(@RequestBody GymMember member) {

	    MembershipPlan plan =
	            pr.findById(member.getMsp().getMid()).orElse(null);
	    member.setMsp(plan);

	    // Joining Date
	    member.setJoiningDate(LocalDate.now());

	    // Expiry Date
	    LocalDate expiryDate =LocalDate.now().plusMonths(plan.getDurationInMonths());
	    member.setExpiryDate(expiryDate);

	    return repo.save(member);
	}
	
	@GetMapping("/expiredMembers")
	public List<GymMember> expiredMembers() {

	    List<GymMember> allMembers = repo.findAll();

	    List<GymMember> expired = new ArrayList<>();

	    for (GymMember gm : allMembers) {

	        if (gm.getExpiryDate() != null &&
	            gm.getExpiryDate().isBefore(LocalDate.now())) {

	            expired.add(gm);
	        }
	    }

	    return expired;
	}
	
	
	////      MEMBER DELETE HONGE
	@DeleteMapping("/delete/{id}")
	public String deleteKarMember (@PathVariable int id) {
		repo.deleteById(id);
		return "Member Deleted Successfully";
	}
	
	@PutMapping("/updateAll/{id}")
	public GymMember updateAll(@PathVariable int id, @RequestBody GymMember gm) {
		GymMember oldGymMember = repo.findById(id).orElse(null);
		if(oldGymMember != null) {
			oldGymMember.setAddress(gm.getAddress());
			oldGymMember.setAge(gm.getAge());
			oldGymMember.setEmail(gm.getEmail());
			oldGymMember.setExpiryDate(gm.getExpiryDate());
			oldGymMember.setJoiningDate(gm.getJoiningDate());
			oldGymMember.setGender(gm.getGender());
			oldGymMember.setPhone(gm.getPhone());
			oldGymMember.setName(gm.getName());
			oldGymMember.setMsp(gm.getMsp());
			return repo.save(oldGymMember);
		}
		return null;
	}
	
	
	@PatchMapping("/updateJoiningDate/{id}")
	public GymMember updateJoiningDate (@RequestBody GymMember gm,@PathVariable int id) {
		GymMember oldGymMember= repo.findById(id).orElse(null);
		if(oldGymMember !=null) {
			oldGymMember.setJoiningDate(gm.getJoiningDate());
			oldGymMember.setExpiryDate(gm.getExpiryDate());
			return repo.save(oldGymMember);
		}
		return null;
	}
	
	@GetMapping("/showAll")
	public List<GymMember> BataooSabKo (){
		
		return repo.findAll();
	}
	
	@GetMapping("/show/{id}")
	public GymMember idSeBatoo (@PathVariable int id){
		return repo.findById(id).orElse(null);
	}
	

}
