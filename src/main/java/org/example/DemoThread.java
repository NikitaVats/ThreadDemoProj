package org.example;
//First way of creating thread using Runnable
public class DemoThread implements Runnable{

    public void run(){
        System.out.println("Run");
        for(int i=0;i<10;i++){
            System.out.println(i);
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                System.out.println(e);
            }
        }
    }

}
