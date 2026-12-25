package com.example.shipments;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
public class ShipmentService {

    private final ParcelRepository parcelRepository;

    public ShipmentService(ParcelRepository parcelRepository) {
        this.parcelRepository = parcelRepository;
    }

    @Transactional
    public Parcel ship(String recipient) {
        Parcel parcel = parcelRepository.save(new Parcel(recipient));

        RestTemplate restTemplate = new RestTemplate();
        String number = restTemplate.postForObject(
                "http://localhost:9099/carrier/v1/labels?ref=" + parcel.getId(), null, String.class);

        parcel.setTrackingNumber(number);
        return parcel;
    }

    @Transactional(readOnly = true)
    public List<Parcel> list() {
        return parcelRepository.findAll();
    }
}
