package com.jpmc.midascore.services;

import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class IncentiveApiClient {
    private static final Logger logger = LoggerFactory.getLogger(IncentiveApiClient.class);
    private final String apiUrl = "http://localhost:8080/incentive";

    @Autowired
    private RestTemplate restTemplate;

    public Incentive getIncentive(Transaction transaction) {
        try {
            return restTemplate.postForObject(apiUrl, transaction, Incentive.class);
        } catch (RestClientException e) {
            logger.error("Failed to call incentive API", e);
            // Return 0 as default if API call fails
            return new Incentive();
        }
    }
}