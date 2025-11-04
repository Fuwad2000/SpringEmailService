package ca.sheridancollege.oladega.repository;

import java.util.ArrayList;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.oladega.bean.Police;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class Police_Repository {
	
	private NamedParameterJdbcTemplate jdbc;
	
	public void addPolice(Police pol) {

		MapSqlParameterSource parameters = new MapSqlParameterSource();
		parameters.addValue("x1",pol.getName());
		parameters.addValue("x2",pol.getSalary());
		parameters.addValue("x3", pol.getYearsExperience());
		
		String query= "INSERT INTO Police_List(name,salary,years_Experience) VALUES"
				+ "(:x1,:x2,:x3)";
		jdbc.update(query,parameters);
		
	}
	
	public ArrayList<Police> getAllPolice() {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		String query= "SELECT * FROM Police_List ";
		ArrayList<Police> policeList = (ArrayList<Police>) jdbc.query(query,parameters,new BeanPropertyRowMapper<Police>(Police.class));
		return policeList;
		
	}


	public void getDeleteRow(int id) {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
	    String query = "DELETE   Police_List  WHERE id=:x0";
	    parameters.addValue("x0", id);
	    jdbc.update(query, parameters);
		
	}

	public Police getRowById(int id) {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		String query="SELECT * FROM Police_List  WHERE id=:x0";
		parameters.addValue("x0", id);
		ArrayList<Police> policeList = (ArrayList<Police>) jdbc.query(query,parameters,new BeanPropertyRowMapper<Police>(Police.class) );
		if( policeList.size()>0)
		{
			return   policeList.get(0);
		}
		else
		{
			return null;
		}

	}

	public void getEditRow(Police pol) {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
	    String query = "UPDATE Police_List SET name=:x1, salary=:x2,"
	    		+ "years_Experience=:x3 WHERE id=:x0";
	    parameters.addValue("x0", pol.getId());
	    parameters.addValue("x1", pol.getName());
		parameters.addValue("x2",pol.getSalary());
		parameters.addValue("x3",pol.getYearsExperience());
	    jdbc.update(query, parameters);
		
	}

	public void deleteAllRows() {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
	    String query = "DELETE Police_List";
	    jdbc.update(query, parameters);
	}

	public void deleteRowById(int id) {
		MapSqlParameterSource parameters = new MapSqlParameterSource();
	    String query = "DELETE Police_List WHERE id=:x0";
	    parameters.addValue("x0", id);
	    jdbc.update(query, parameters);
	}


}
