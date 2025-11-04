package ca.sheridancollege.oladega.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.sheridancollege.oladega.bean.Police;

import ca.sheridancollege.oladega.emails.EmailServiceImpl;
import ca.sheridancollege.oladega.repository.Police_Repository;
import jakarta.mail.MessagingException;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class Police_Controller {
	
	private Police_Repository polRepo;
	
	private EmailServiceImpl esi;
	@GetMapping("/")
	public String rootPage()
	{
		return "root.html";
	}
	@GetMapping("/home/emailPage")
	public String emailPage()
	{
		return "emailPage.html";
	}
	
	@PostMapping("/home/editPageSubmit")
	public String getEmailForm(@RequestParam String email)
	{
		try {
			esi.sendMailWithInline("Fuwad", "Student ID: 991540241",polRepo.getAllPolice(),email,"message from Fuwad");
		}
		catch(MessagingException e) {
			e.printStackTrace();
		}

		return "redirect:/";
	}
	@GetMapping("/home/addPage")
	public String getAddPage(Model model)
	{
		model.addAttribute("police", new Police());
		return "addPage.html";
	}
	
	@PostMapping("/home/addPageSubmit")
	public String getSubmitedForm(@ModelAttribute Police pol)
	{
		polRepo.addPolice(pol);
		return "redirect:/home/addPage";
	}
	@GetMapping("/home/viewPage")
	public String getViewPage(Model model)
	{
	
		model.addAttribute("police",polRepo.getAllPolice());
		return "viewPage.html";
	}
	@GetMapping("/delete/{id}")
	public String getDeletePage(Model model, @PathVariable int id)
	{
		polRepo.deleteRowById(id);
		return  "redirect:/home/viewPage";
	}
	

}
