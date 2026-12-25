package com.example.stores;

public record StoreResponse(int id, String label, String city, Contact contact, StoreStatus status) {
}
