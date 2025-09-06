package org.example;

import jdk.jshell.spi.ExecutionControl;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordHelper {
    public boolean validate(String password) {
        if(password==null)
        {
            return false;
        }
        else {
            String PasswordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#&*()\\$\\=]).{8,}$";
            Pattern pattern = Pattern.compile(PasswordRegex);
            Matcher matcher = pattern.matcher(password);
            return matcher.matches();
        }

    }

    public boolean validate_beforeRefactor(String password) {
        if(password==null)
        {
            return false;
        }
        else if(password.length()<8){
            return false;
        }
        else if(password.contains(" "))
        {
            return false;
        }
        else if(!upperCaseContain(password))
        {
            return false;
        }
        else if(!lowerCaseContain(password))
        {
            return false;
        }
        else if(!digitContain(password))
        {
            return false;
        }
        else if(!specialCharContain(password))
        {
            return false;
        }

        return true;
    }

    private boolean upperCaseContain(String str){
        for(char c:str.toCharArray()){
            if(Character.isUpperCase(c)){
                return true;
            }
        }
        return false;
    }

    private boolean lowerCaseContain(String str){
        for(char c:str.toCharArray()){
            if(Character.isLowerCase(c)){
                return true;
            }
        }
        return false;
    }

    private boolean digitContain(String str){
        for(char c:str.toCharArray()){
            if(Character.isDigit(c)){
                return true;
            }
        }
        return false;
    }

    private boolean specialCharContain(String str){
        for(char c:str.toCharArray()){
            if(!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)){
                return true;
            }
        }
        return false;
    }
}
