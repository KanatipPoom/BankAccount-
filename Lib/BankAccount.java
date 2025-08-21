package Lib;


public class BankAccount {
 long balance = 0;

 public synchronized void  deposit(double amount){
 balance+=amount;
 }

 public synchronized void withdraw(double amount){
if (balance>=amount) {
        balance-=amount;
}

 }
 public long getBalance(){
    return this.balance;
 }
    
}