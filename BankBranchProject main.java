/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bankbeanchproject;

/**
 *
 * @author ELSAKR TECH
 */
public class BankBeanchProject {

public class TestQueue {

    public static void main(String[] args) {

        TellerQueue q = new TellerQueue();

        Request r1 = new Request(5001, "Deposit", 1000);
        Request r2 = new Request(5002, "Withdraw", 500);
        Request r3 = new Request(5003, "Deposit", 2000);
        Request r4 = new Request(5004, "Withdraw", 300);

        System.out.println(q.enqueue(r1));
        System.out.println(q.enqueue(r2));
        System.out.println(q.enqueue(r3));
        System.out.println(q.enqueue(r4));

        q.display();

        Request removed = q.dequeue();

        System.out.println("Removed account: " + removed.accountNo);

        System.out.println(q.enqueue(r4));

        q.display();

        System.out.println("First account: " + q.peek().accountNo);

        System.out.println("Contains 5004? " + q.contains(5004));

        System.out.println("Queue count: " + q.count());
    }
  }
}