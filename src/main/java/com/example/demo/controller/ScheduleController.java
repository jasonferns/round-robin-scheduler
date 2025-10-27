package com.example.demo.controller;

import java.time.LocalDate;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Schedule;
import com.example.demo.service.ScheduleService;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {

	@Autowired
	private ScheduleService scheduleService;

	@PostMapping("/generate")
	public ResponseEntity<?> generate(@RequestParam("baseDate") String baseDateStr) {

		try {
			LocalDate baseDate = LocalDate.parse(baseDateStr);
			scheduleService.generateFromBaseDate(baseDate);
			return ResponseEntity.ok("Schedule created successfully.");
		} catch (Exception ex) {
			return ResponseEntity.badRequest().body("Error generating schedule:" + ex.getMessage());
		}

	}

	@GetMapping("/all")
	public ResponseEntity<List<Schedule>> getAllSchedules() {
		List<Schedule> schedules = scheduleService.getAllSchedules();
		return ResponseEntity.ok(schedules);
	}

	@GetMapping("/jersey-report")
	public ResponseEntity<?> getJerseyMatchingReport() {

		try {
			Map<String, List<String>> report = scheduleService.getTeamsWithMatchingJersey();
			return ResponseEntity.ok(report);
		}

		catch (Exception ex) {
			return ResponseEntity.badRequest().body("Error:" + ex.getMessage());
		}
	}

}
