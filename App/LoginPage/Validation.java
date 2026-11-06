package App.LoginPage;

import App.CustomExceptions.CustomExceptions;

public class Validation {
    CustomExceptions customExceptions = new CustomExceptions();
    public boolean validateUsername(String username){
        return (Login.credentials.get(username) == null);
    }
    public boolean validatePasswordLength(String password){
        return (password.length() < 8);
    }
    public boolean validatePassword(String password){
        boolean isNumber = false, isLowerLetter = false, isUpperLetter = false;

        for(int i=0; i<password.length(); i++){
            // System.out.println(isLowerLetter+" "+isUpperLetter+" "+isNumber);
            if(!isLowerLetter && (97 <= password.charAt(i) && password.charAt(i) <= 122)){
                isLowerLetter = true;
            }
            else if(!isUpperLetter && (65 <= password.charAt(i) && password.charAt(i) <= 90)){
                isUpperLetter = true;
            }
            else if(!isNumber && ((0 <= password.charAt(i) - '0') && (password.charAt(i) - '0' <= 9))){
                isNumber = true;
            }
            if(isLowerLetter && isUpperLetter && isNumber){
                return true;
            }
        }
        return false;
    }
}
