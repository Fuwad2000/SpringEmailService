package ca.sheridancollege.oladega.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Police {
	private int id;
	private String name;
	private double salary;
	private int yearsExperience;

}
