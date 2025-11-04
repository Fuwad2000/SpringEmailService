package ca.sheridancollege.oladega.controller;

import ca.sheridancollege.oladega.bean.User;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.sheridancollege.oladega.repository.SecurityRepository;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class SecurityController {

	private SecurityRepository secRepo;
	@GetMapping("/login")
	public String loginPage()
	{
		return "loginPage.html";
	}
	
	@GetMapping("/accessDenied")
	public String accessDenied()
	{
		return "accessDenied.html";
	}
	
	@GetMapping("/home/registrationPage")
	public String registrationPage(Model model)
	{
		ArrayList<String> roles = new ArrayList<>();
		roles.add("BOSS");
		roles.add("GUEST");
		System.out.println(secRepo.getRolesNames());
		model.addAttribute("roles",roles);
		return "Registration.html";
	}
	
	@PostMapping("/register")
	public String processRegistrationPage(@RequestParam String username,
										 @RequestParam String password,
										 @RequestParam String role,
										 
										 Model model
										 
			)
	{
		User checkUser = secRepo.findUserByUserName(username);
		if(checkUser != null)
		{
			ArrayList<String> roles = new ArrayList<>();
			roles.add("BOSS");
			roles.add("GUEST");
			System.out.println(secRepo.getRolesNames());
			model.addAttribute("roles",roles);
			model.addAttribute("annouce","This user already exist.");
			
			return "Registration.html";
		}
		else
		{
			secRepo.addNewUser(username, password);
			long userId = secRepo.findUserByUserName(username).getUserId();
			if(role.equals("BOSS"))
			{
				 secRepo.assignUserRole(userId, 1);
			}
			
			if(role.equals("GUEST"))
			{
				 secRepo.assignUserRole(userId, 2);
			}
			return "redirect:/";

			
		}
		

		
	}


}
