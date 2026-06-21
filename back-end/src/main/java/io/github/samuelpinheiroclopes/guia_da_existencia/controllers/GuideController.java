package io.github.samuelpinheiroclopes.guia_da_existencia.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.samuelpinheiroclopes.guia_da_existencia.dtos.GuideResponse;
import io.github.samuelpinheiroclopes.guia_da_existencia.dtos.UserPrompt;
import io.github.samuelpinheiroclopes.guia_da_existencia.services.GuideService;

@RestController
@RequestMapping("/v1/guide")
public class GuideController {
	private final GuideService guideService;
	
	@Autowired
	public GuideController(final GuideService guideService) {
		this.guideService = guideService;
	}
	
	@PostMapping
	public ResponseEntity<GuideResponse> guide(@RequestBody final UserPrompt userPrompt) {
		return ResponseEntity.ok(this.guideService.guide(userPrompt));
	}
}
