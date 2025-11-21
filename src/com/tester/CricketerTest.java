package com.tester;
import com.exception.CricketException;
import com.service.CricketService;
import com.service.CricketServiceImpl;
import java.util.Scanner;

public class CricketerTest {
    public static void main(String[] args) throws CricketException {
        boolean flag = false;
        CricketService cService = new CricketServiceImpl();
        cService.add("P1",21,"Abc1@gmail.com","1234567890",6);
        cService.add("P2",22,"Abc2@gmail.com","1234567890",7);
        cService.add("P3",23,"Abc3@gmail.com","1234567890",8);
        cService.add("P4",24,"Abc4@gmail.com","1234567890",9);
        cService.add("P5",25,"Abc5@gmail.com","1234567890",10);
        try(Scanner sc = new Scanner(System.in)) {
            while (!flag){



                System.out.println("1. Add Cricketers ------------------------");
                System.out.println("2. Modify Rating  ------------------------");
                System.out.println("3. Search Player  ------------------------");
                System.out.println("4. Display All    ------------------------");
                System.out.println("5. Display All in Sorted Form by Rating --");
                System.out.println("6. Exit           ------------------------");

                try{
                    switch (sc.nextInt()){
                        case 1:
                            System.out.println("Enter Details (1. Name | 2. Age | 3. Email | 4. Phone | 5. Ratings)");
                            cService.add(sc.next(),sc.nextInt(),sc.next(),sc.next(),sc.nextInt());
                            break;
                        case 2:
                            System.out.println("Modify Rating (1. Player Id | 2. Rating)");
                            cService.update(sc.nextInt(),sc.nextInt());
                            break;
                        case 3:
                            System.out.println("Search Player (Player Id)");
                            cService.search(sc.nextInt());
                            break;
                        case 4:
                            System.out.println("All PLayers ");
                            cService.display();
                            break;
                        case 5:
                            System.out.println("All Players Sorted by Rating");
                            cService.displaySort();
                            break;
                        case 6:
                            flag = true;
                    }
                }catch (Exception e){
                    System.out.println("Error : " + e.getMessage());
                }


            }
        }
    }
}

