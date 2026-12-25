package com.example.onboarding;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class OnboardingService {

    private final AtomicInteger sequence = new AtomicInteger();

    public Map<String, Map<String, Object>> create(Map<String, Map<String, Object>> body) {
        Map<String, Object> identity = body.get("identity");
        Map<String, Object> address = body.get("address");
        Map<String, Object> contact = body.get("contact");
        Map<String, Object> company = body.get("company");
        Map<String, Object> options = body.get("options");

        String firstName = (String) identity.get("firstName");
        String lastName = (String) identity.get("lastName");
        LocalDate birthDate = LocalDate.parse((String) identity.get("birthDate"));
        String nationality = (String) identity.get("nationality");
        String street = (String) address.get("street");
        String zipCode = (String) address.get("zipCode");
        String city = (String) address.get("city");
        String country = (String) address.get("country");
        String email = (String) contact.get("email");
        String phone = (String) contact.get("phone");
        String companyName = (String) company.get("name");
        String vatNumber = (String) company.get("vatNumber");
        int employees = (Integer) company.get("employees");
        boolean newsletter = (Boolean) options.get("newsletter");
        String language = (String) options.get("langage");

        Map<String, Object> customer = new LinkedHashMap<>();
        customer.put("id", sequence.incrementAndGet());
        customer.put("displayName", firstName + " " + lastName.toUpperCase());
        customer.put("adult", birthDate.isBefore(LocalDate.now().minusYears(18)));
        customer.put("nationality", nationality);
        customer.put("fullAddress", street + ", " + zipCode + " " + city + ", " + country);
        customer.put("email", email);
        customer.put("phone", phone);
        customer.put("company", companyName + " (" + vatNumber + ")");
        customer.put("segment", employees > 250 ? "LARGE" : "SMALL");
        customer.put("newsletter", newsletter);
        customer.put("language", language);
        return Map.of("customer", customer);
    }
}
