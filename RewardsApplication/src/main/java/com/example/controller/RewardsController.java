package com.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.CustomerRewards;
import com.example.model.Transaction;
import com.example.service.RewardsService;

import jakarta.validation.Valid;

@RestController
public class RewardsController {

	@Autowired
	private RewardsService rewardsService;

	@PostMapping(path = "/rewards", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Map<String, CustomerRewards> calculateRewards(@Valid @RequestBody List<@Valid Transaction> transactions) {
		return rewardsService.findTotalRewardsPerCustomer(transactions);
	}
	
	@GetMapping("/testRewards")
    public Map<String, CustomerRewards> computeSample() {
        return rewardsService.findTotalRewardsPerCustomer(rewardsService.sampleData());
    }

}
