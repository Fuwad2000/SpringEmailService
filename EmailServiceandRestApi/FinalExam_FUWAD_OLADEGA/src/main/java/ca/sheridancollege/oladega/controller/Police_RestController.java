package ca.sheridancollege.oladega.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.oladega.bean.Police;
import ca.sheridancollege.oladega.repository.Police_Repository;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/Polices")
public class Police_RestController {
	
	private Police_Repository polRepo;
	@GetMapping(value={"","/"})
	public List<Police> rootToot()
	{
		return  polRepo.getAllPolice();
	}
	@GetMapping(value="/{id}")
	public Police getATeacher(@PathVariable int id)
	{
		return  polRepo.getRowById(id);
	}
	
	@PostMapping(value={"","/"}, headers= {"Content-type=application/json"})
	public String postCollection(@RequestBody Police pol)
	{
		polRepo.addPolice(pol);
		 return  "The user with the name: "+polRepo.getAllPolice().get(polRepo.getAllPolice().size()-1).getName()+" Is scucessfully added";
	}
	
	@PutMapping(value={"","/"}, headers= {"Content-type=application/json"})
	public void updateCollectionStudent(@RequestBody List<Police> policeList)
	{
		for(Police pol:  policeList)
		{
			polRepo.getEditRow(pol);
			
		}
		
	}
	@PutMapping(value="/{id}", headers= {"Content-type=application/json"})
	public double updateAStudent(@RequestBody Police police, @PathVariable int id)
	{
		Police pol = polRepo.getRowById(id);
        double progressiveTax=0.00;
        if(pol.getSalary()<40000)
        {
        	progressiveTax= 0.2 * pol.getSalary(); 
        }
        else if(pol.getSalary()>=40000 && pol.getSalary()<=100000 )
        {
        	progressiveTax= 8000 + 0.3*(pol.getSalary()-40000); 
        }
        else {
        	progressiveTax= 26000 + 0.4*(pol.getSalary()-100000); 

        }
       return progressiveTax;
		
	}
	
	@DeleteMapping(value={"/{id}"})
	public void deleteAsPolice(@PathVariable int id)
	{
		polRepo.getDeleteRow(id);
	}
	@DeleteMapping(value={"","/"}, headers= {"Content-type=application/json"})
	public void deletePolice()
	{
		polRepo.deleteAllRows(); 
	}


}
