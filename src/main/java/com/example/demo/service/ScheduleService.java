package com.example.demo.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.exception.ScheduleGenerationException;
import com.example.demo.model.Schedule;
import com.example.demo.model.Team;
import com.example.demo.repository.ScheduleRepository;
import com.example.demo.repository.TeamRepository;

@Service
public class ScheduleService {

	private static final Logger logger = LoggerFactory.getLogger(ScheduleService.class);

	@Autowired
	private TeamRepository teamRepo;

	@Autowired
	private ScheduleRepository scheduleRepo;

	@Transactional
	public void generateFromBaseDate(LocalDate baseDate) {

		logger.info("Starting schedule generation from base date: {}", baseDate);

		List<Team> teams = teamRepo.findAll();

		logger.debug("Found {} teams", teams.size());

		if (teams == null || teams.size() < 2) {
			logger.error("Insufficient teams :{}", teams == null ? 0 : teams.size());
			throw new ScheduleGenerationException("Atleast 2 required");
		}

		if (teams.size() % 4 != 0) {
			logger.error("Invalid team count :{}. Must be multiple of 4", teams.size());
			throw new ScheduleGenerationException("Must be multiple of 4");
		}

		try {
			scheduleRepo.deleteAll();
			logger.info("Cleared existing schedules");

			int matchCount = 0;
			LocalDate current = baseDate;

			for (int i = 0; i < teams.size(); i++) {
				for (int j = 0; j < teams.size(); j++) {

					if (i == j)
						continue;

					Team home = teams.get(i);
					Team away = teams.get(j);

					DayOfWeek dow = current.getDayOfWeek();
					LocalTime time = (dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY) ? LocalTime.of(18, 0)
							: LocalTime.of(19, 0);

					Schedule s = new Schedule();
					s.setDate(current);
					s.setTime(time);
					s.setHomeTeam(home.getName());
					s.setAwayTeam(away.getName());
					s.setHomeJersey(home.getJerseyHome());
					s.setAwayJersey(away.getJerseyAway());
					s.setGround(home.getHomeGround());

					scheduleRepo.save(s);
					matchCount++;
					current = current.plusDays(1);

					logger.debug("Created match {} :{} vs {} at {}", matchCount, home.getName(), away.getName(),
							s.getGround());

				}
			}

			logger.info("Schedule generation completed. Total matches: {}", matchCount);
		} catch (Exception ex) {
			logger.error("Schedule generation error", ex);
			throw new ScheduleGenerationException("Failed:" + ex.getMessage(), ex);
		}
	}

	public Map<String, List<String>> getTeamsWithMatchingJersey() {

		List<Team> teams = teamRepo.findAll();

		Map<String, List<String>> jerseyColorMap = new HashMap<>();

		for (Team team : teams) {
			jerseyColorMap.computeIfAbsent(team.getJerseyHome(), k -> new ArrayList<>()).add(team.getName() + "(Home)");

			jerseyColorMap.computeIfAbsent(team.getJerseyAway(), k -> new ArrayList<>()).add(team.getName() + "(Away)");
		}

		Map<String, List<String>> matchingJerseys = jerseyColorMap.entrySet().stream()
				.filter(entry -> entry.getValue().size() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

		return matchingJerseys;

	}

	public List<Schedule> getAllSchedules() {
		logger.debug("Fetching all schedules");
		return scheduleRepo.findAll();
	}
}