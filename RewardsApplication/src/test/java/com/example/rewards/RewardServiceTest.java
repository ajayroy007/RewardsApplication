package com.example.rewards;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.example.model.Transaction;
import com.example.service.RewardsService;
import static org.assertj.core.api.Assertions.assertThat;
public class RewardServiceTest {
	private final RewardsService rewardsService = new RewardsService();

    @Test
    void pointsRuleExamples() {
        assertThat(rewardsService.calculateTotalPoints(new BigDecimal("49.99"))).isEqualTo(0);
        assertThat(rewardsService.calculateTotalPoints(new BigDecimal("50.00"))).isEqualTo(0); 
        assertThat(rewardsService.calculateTotalPoints(new BigDecimal("75.00"))).isEqualTo(25); 
        assertThat(rewardsService.calculateTotalPoints(new BigDecimal("120.00"))).isEqualTo(90); 
        assertThat(rewardsService.calculateTotalPoints(new BigDecimal("200.00"))).isEqualTo(250);
    }

    @Test
    void aggregatesByCustomerAndMonth() {
        var transactions = List.of(
            new Transaction("C1", new BigDecimal("120.00"), LocalDate.parse("2025-08-21")),
            new Transaction("C1", new BigDecimal("75.00"),  LocalDate.parse("2025-09-10")),
            new Transaction("C1", new BigDecimal("200.00"), LocalDate.parse("2025-10-05"))
        );

        Map<String, ?> result = rewardsService.findTotalRewardsPerCustomer(transactions);
        assertThat(result).containsKey("C1");
    }

}
