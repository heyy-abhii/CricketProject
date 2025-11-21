package com.service;

import com.exception.CricketException;

public interface CricketService {

    void add(String name, int age, String email, String phone, int rating) throws CricketException;

    void update(int pId, int rating);

    void search(int pId);

    void display();

    void displaySort();
}
