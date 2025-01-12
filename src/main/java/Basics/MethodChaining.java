package Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MethodChaining {

    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple","Oranges","Banana");

        //Append word fruit with all items

        /*List<String> customNames= new ArrayList<String>();

        for(String s:fruits){
            String newName= s+" Fruit";
            customNames.add(newName);
        }

        System.out.println("Before changes are done----"+ fruits);
        System.out.println("After changes are done " + customNames);
    */

    //Stream<String> fruitsStream = fruits.stream();
      //  Stream<String> fruitsMapStream = fruitsStream.map(e -> e + " fruit");

        //Stream<String> fruitsStream = fruits.stream();
        //Stream<String> fruitsMapStream = fruits.stream().map(e -> e + " fruit");
        List<String> finalList = fruits.stream().map(e -> e + " fruit").collect(Collectors.toList());

        System.out.println(finalList);
    }




    //using streams
}
