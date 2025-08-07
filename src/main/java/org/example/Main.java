package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.lang.Thread;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   static Map<Character,Integer> map;
    class Cache {
        String name;
        LocalDateTime ttl;
    }
    public static void compute(String name){

            for (int i = 0; i < name.length(); i++) {
                int x = map.getOrDefault(name.charAt(i), 0);
                map.put(name.charAt(i), x + 1);

            }
            for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                if (entry.getValue() > 1) {
                    System.out.println(entry.getKey() + " " + entry.getValue());
                }
            }

    }
    public static void main(String[] args) {

            //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.


//         String name="aabbcdc";
//         String name1="Nikita";
//         List<String> list=new ArrayList<>();
//         list.add(name1);
//         map=new HashMap<>();
//
//
//         for(String name:list){
//             compute(name);
//         }
        DemoThread t=new DemoThread();
        Thread thread=new Thread(t);
        thread.start();



        DemoAnotherThread t1=new DemoAnotherThread();

        t1.start();
        Thread curThread=Thread.currentThread();

        System.out.println(curThread.getName());



    }
}