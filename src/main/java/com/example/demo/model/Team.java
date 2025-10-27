package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Team {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Team name is required")
	private String name;
	
	@NotBlank(message = "Home jersey color is required")
	private String jerseyHome;
	
	@NotBlank(message = "Away jersey color is required")
	private String jerseyAway;
	
	@NotBlank(message = "Home ground is required")
	private String homeGround;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getJerseyHome() {
		return jerseyHome;
	}

	public void setJerseyHome(String jerseyHome) {
		this.jerseyHome = jerseyHome;
	}

	public String getJerseyAway() {
		return jerseyAway;
	}

	public void setJerseyAway(String jerseyAway) {
		this.jerseyAway = jerseyAway;
	}

	public String getHomeGround() {
		return homeGround;
	}

	public void setHomeGround(String homeGround) {
		this.homeGround = homeGround;
	}

}
