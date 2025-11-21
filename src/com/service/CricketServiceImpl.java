package com.service;

import com.core.Cricketer;
import com.exception.CricketException;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class CricketServiceImpl implements CricketService{
    Map<Integer, Cricketer> cricketer = new HashMap<>();
    @Override
    public void add(String name, int age, String email, String phone, int rating) throws CricketException{
        if (name.isEmpty()) throw new CricketException("Invalid Input!! Name Cannot be empty");
        if (age<=18) throw new CricketException("Invalid Input!! Minor Can't Participate");
        if (email.isEmpty()) throw new CricketException("Invalid Input!! Email Cannot be empty");
        if (phone.isEmpty() || phone.length()!=10) throw new CricketException("Invalid Input!! Invalid Phone Number");
        if (rating < 1 || rating >10) throw new CricketException("Invalid Input!! Invalid Rating");
        Cricketer c =new Cricketer(name,age,email,phone,rating);
        cricketer.put(c.getpId(),c);
        System.out.println(c);
    }

    @Override
    public void update(int pId, int rating) {
        cricketer.values()
                .stream()
                .filter(s->s.getpId() == pId)
                .peek(c->c.setRating(rating));
    }

    @Override
    public void search(int pId) {
        for (Cricketer c : cricketer.values()){
            if (c.getpId()==pId){
                System.out.println(c);
            }
        }
    }

    @Override
    public void display() {
        for (Cricketer c : cricketer.values()){
            System.out.println(c);
        }
    }

    @Override
    public void displaySort() {
        Comparator<Cricketer> com = (c1,c2)-> Integer.compare(c1.getRating(), c2.getRating());
        cricketer.values()
                .stream()
                .sorted(com)
                .forEach(c->System.out.println(c));
    }




}
