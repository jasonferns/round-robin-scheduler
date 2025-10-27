package com.example.demo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.demo.model.Team;
import com.example.demo.repository.TeamRepository;

@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner initDatabase(TeamRepository teamRepo) {

		return args -> {
			teamRepo.save(createTeam("Team A", "Red", "Blue", "Bambolim Stadium"));
			teamRepo.save(createTeam("Team B", "Black", "Green", "Fatorda Stadium"));
			teamRepo.save(createTeam("Team C", "Blue", "White", "Tilak Maidan"));
			teamRepo.save(createTeam("Team D", "White", "Red", "Duler Stadium"));
		};

	}

	private Team createTeam(String name, String jerseyHome, String jerseyAway, String homeGround) {

		Team team = new Team();
		team.setName(name);
		team.setJerseyHome(jerseyHome);
		team.setJerseyAway(jerseyAway);
		team.setHomeGround(homeGround);
		return team;

	}

}
