package ca.sheridancollege.oladega;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import ca.sheridancollege.oladega.bean.Police;

import ca.sheridancollege.oladega.repository.Police_Repository;


@SpringBootTest
@AutoConfigureMockMvc
class FinalExamFuwadOladegaApplicationTests {
	@Autowired
	private MockMvc mockMvc;
	
	@Test
	public void getrootPageTest() throws Exception{
		this.mockMvc.perform(get("/"))
		.andExpect(status().isOk())
		.andExpect(view().name("root.html"));
	}


	@Test
	@WithMockUser(roles="GUEST")
	public void getAddPageTestFail() throws Exception{
		this.mockMvc.perform(get("/home/addPage"))
		.andExpect(status().isFound())
		.andExpect(redirectedUrl("/accessDenied"));
	}
	
	@Test
	@WithMockUser(roles="BOSS")
	public void getAddPageTestSucess() throws Exception{
		this.mockMvc.perform(get("/home/addPage"))
		.andExpect(model().attributeExists("police"))
		.andExpect(status().isOk())
		.andExpect(view().name("addPage.html"));
	}
	
	@Test
	@WithMockUser(roles="BOSS")
	public void testProceedSubmitSuccess() throws Exception{
		this.mockMvc.perform(post("/home/addPageSubmit").flashAttr("police",new Police()))
		.andExpect(status().isFound())
		.andExpect(redirectedUrl("/home/addPage"));
	}
	
	@Test
	@WithMockUser(roles="GUEST")
	public void testProceedSubmitFail() throws Exception{
		this.mockMvc.perform(post("/home/addPageSubmit").flashAttr("police",new Police()))
		.andExpect(status().isFound())
		.andExpect(redirectedUrl("/accessDenied"));
	}
	
	@Test
		public void testViewPageGuest() throws Exception{
		this.mockMvc.perform(get("/home/viewPage"))
		.andExpect(model().attributeExists("police"))
		.andExpect(status().isOk())
		.andExpect(view().name("viewPage.html"));
	}
	

	@Test
	@WithMockUser(roles="BOSS")
	public void testDeleteSuccess() throws Exception
	{
		this.mockMvc.perform(get("/delete/{id}",1))
		.andExpect(status().isFound())
		.andExpect(redirectedUrl("/home/viewPage"));
	}

	@Test
	@WithMockUser(roles="GUEST")
	public void testDeleteFail() throws Exception
	{
		this.mockMvc.perform(get("/delete/{id}",1))
		.andExpect(status().isFound())
		.andExpect(redirectedUrl("/accessDenied"));
	}
	
	@Autowired
	private Police_Repository polRepo;
	@Test
	public void testGetAllPolice()
	{
		ArrayList<Police> pol= polRepo.getAllPolice();
		if(pol.size()>0)
		assert true;
		else
		assert false;
	}

	@Test
	public void testaddPolice()
	{
		int size1 = polRepo.getAllPolice().size();
		polRepo.addPolice(new Police());
		int size2 = polRepo.getAllPolice().size();
		assertTrue(size2 == size1+1);
	}
	
	@Test
	public void testGetPoliceById()
	{
		Police pol = polRepo.getRowById(1);
		if(pol != null)
		assert true;
		else
		assert false;
	}
	

	
	@Test
	void contextLoads() {
	}

}
