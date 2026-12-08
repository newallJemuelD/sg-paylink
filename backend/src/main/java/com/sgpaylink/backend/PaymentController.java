package com.sgpaylink.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @GetMapping("/corridors")
    public List<Map<String, String>> getCorridors() {
        return List.of(
            Map.of(
                "sourceCountry", "SG",
                "destinationCountry", "MY",
                "sourceCurrency", "SGD",
                "destinationCurrency", "MYR",
                "status", "SIMULATED"
            )
        );
    }
}