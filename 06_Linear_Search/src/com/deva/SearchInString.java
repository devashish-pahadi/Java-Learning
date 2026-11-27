package com.deva;

import java.util.Arrays;

public class SearchInString {
    static void main(String[] args) {
        String str = "Dev";
        char target = 'e';
        System.out.println(search(str, target));
        System.out.println(Arrays.toString(str.toCharArray()));
    }

    static boolean search2(String str, char target) {
        if(str.isEmpty()) {
            return false;
        }
        for(char ch : str.toCharArray()){

            if(ch == target){
                return true;
            }
        }
        return false;
    }

    static boolean search(String str, char target) {
        if(str.isEmpty()) {
            return false;
             }
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == target){
                return true;
            }

        }
        return false;
    }
}
