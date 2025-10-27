package com.example.demo.model;

import jakarta.persistence.*;
import java.time.*;

@Entity
public class Schedule {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private LocalDate date;
	private LocalTime time;

	private String homeTeam;
	private String awayTeam;

	private String homeJersey;
	private String awayJersey;

	private String ground;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getTime() {
		return time;
	}

	public void setTime(LocalTime time) {
		this.time = time;
	}

	public String getHomeTeam() {
		return homeTeam;
	}

	public void setHomeTeam(String homeTeam) {
		this.homeTeam = homeTeam;
	}

	public String getAwayTeam() {
		return awayTeam;
	}

	public void setAwayTeam(String awayTeam) {
		this.awayTeam = awayTeam;
	}

	public String getHomeJersey() {
		return homeJersey;
	}

	public void setHomeJersey(String homeJersey) {
		this.homeJersey = homeJersey;
	}

	public String getAwayJersey() {
		return awayJersey;
	}

	public void setAwayJersey(String awayJersey) {
		this.awayJersey = awayJersey;
	}

	public String getGround() {
		return ground;
	}

	public void setGround(String ground) {
		this.ground = ground;
	}

}
