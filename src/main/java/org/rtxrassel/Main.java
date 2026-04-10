package org.rtxrassel;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 2, 34, 34, 54);
//        for (int i:list){
////            if (i%2==0){
////                System.out.println(i);
////            }
//
//            System.out.println(i);
//
//        }

//        list.stream()
//                .filter(x-> x%2==0)
//                .forEach(System.out::println);

//        list.stream()
//                .sorted()
//                .forEach(System.out::println);


        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 4, 3, 5, 65, 7, 8, 8);

//    long total = list1.stream()
//            .filter(x->x%2==0)
//            .count();
//        System.out.println(total);

        List<Integer> newList = list1.stream()
                .filter(x -> x > 4)
                .toList();
        System.out.println(newList);


        List<String> names = Arrays.asList("Rassel Hassan", "Siam Khan", "Akbar Khan", "Riya Moni");
        long count = names.stream()
                .filter(name-> name.startsWith("R"))
                .count();
        System.out.println("Count: "+count);


        List<String> listas =names.stream()
                .filter(name1-> name1.startsWith("R")&& name1.length()>=17)
                .map(String::toUpperCase)
                .toList();
        System.out.println(listas);


        List<String> studentName = Arrays.asList("Siam","Efraz Khan","Taslim jara","nasrin Khan","Nurseba","Habibur");
        List<String> condition = studentName.stream()
                .filter(name->name.startsWith("T"))
                .filter(name->name.length()>8)
                .map(String::toUpperCase)
                .toList();
        long resutl = condition.size();

        System.out.println("Student: "+condition);
        System.out.println("Count: "+resutl);





    }
}
