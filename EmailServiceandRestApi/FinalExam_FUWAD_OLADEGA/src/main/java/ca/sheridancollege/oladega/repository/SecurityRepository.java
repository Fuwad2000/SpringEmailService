package ca.sheridancollege.oladega.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.oladega.bean.User;
import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor

public class SecurityRepository {
	private NamedParameterJdbcTemplate jdbc;
	
	public User findUserByUserName(String username)
	{
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		String query = "SELECT * FROM Sec_User WHERE userName=:meow";
		parameters.addValue("meow", username);
		List<User> user = jdbc.query(query, parameters, new BeanPropertyRowMapper<>(User.class));
		if(user.size()>0)
		{
			return user.get(0);
		}
		else
		{
			return null;
		}
	}
	public List<String> getRolesByUser(long userId)
	{
		List<String> userList = new ArrayList<>();
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		String query = "SELECT roleName FROM SEC_ROLE WHERE roleId in( SELECT roleId FROM USER_ROLE WHERE userId=:meow)";
		parameters.addValue("meow", userId);
		List<Map<String,Object>> rows = jdbc.queryForList(query,parameters);
		for(Map<String,Object> row: rows)
		{
			userList.add((String)row.get("roleName"));
		}
		return userList;
	}
	
	

	public void addNewUser(String username, String password) {
		BCryptPasswordEncoder  encoder = new BCryptPasswordEncoder();
		String encodedPassword = encoder.encode(password);
		MapSqlParameterSource parameters2 = new MapSqlParameterSource();
		String query2 = "insert into SEC_User (userName, encryptedPassword, ENABLED)"
				+ "values (:x1,:x2,1)";
		parameters2.addValue("x1", username);
		parameters2.addValue("x2", encodedPassword);
		
		jdbc.update(query2, parameters2);
	}
	
	public void assignUserRole(long userId, long  roleId)
	{
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		String query = "insert into user_role (userId, roleId)"
				+ "values (:x1,:x2)";
		parameters.addValue("x1", userId);
		parameters.addValue("x2", roleId);
		
		jdbc.update(query, parameters);
		
	}
	
	public List<String> getRolesNames()
	{
		List<String> userList = new ArrayList<>();
		MapSqlParameterSource parameters = new MapSqlParameterSource();
		String query = "SELECT roleName FROM SEC_ROLE WHERE roleId in(SELECT roleId FROM USER_ROLE)";
		List<Map<String,Object>> rows = jdbc.queryForList(query,parameters);
		for(Map<String,Object> row: rows)
		{
			userList.add((String)row.get("roleName"));
		}
		return userList;
	}

}
