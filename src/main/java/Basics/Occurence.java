package Basics;

import java.util.HashMap;
import java.util.Map;

public class Occurence {


    public static void charCount (String s)
    {
        HashMap<Character, Integer> hashMap = new HashMap<Character,Integer>();

        // convert the string into char array

        char[] strArray = s.toCharArray();
        for (char c: strArray)
        {
            if(hashMap.containsKey(c)){
                hashMap.put(c,hashMap.get(c)+1);
            }
            else {
                hashMap.put(c,1);
            }
        }

        //print the hashmap
        for(Map.Entry entry :hashMap.entrySet())
        {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

    }
    public static void main(String[] args) {
        String str = "Mayur Baghla";

    }
}
