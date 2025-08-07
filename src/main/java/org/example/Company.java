package org.example;

public class Company {

    int n;
    boolean check=false;

   synchronized public void produce_item(int n){
       if(check){
           try {
               wait();
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
        this.n=n;
        System.out.println("Produces: "+this.n);
        check=true;

           notify();

    }

    synchronized public int consume_item(){
       if(!check) {
           try {
               wait();
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }
        System.out.println("Consumed: "+this.n);
       check=false;
       notify();
        return this.n;
    }
}
