/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication40;

import java.util.Scanner;
public class JavaApplication40 {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Email = input.next();
        System.out.println(extractDomain(Email));
        
        
    }
 
    
    public static String extractDomain (String name){
        
        name = name.trim();
        int location = name.indexOf('@');
        
        if (name.indexOf('@') == -1 || name.length() == location) {
            return "Invalid Email";
        }
        else  { name = name.substring(location + 1);
               name = name.toLowerCase();
        }
               
        
        
        return name;
    }
    
    
    
}

