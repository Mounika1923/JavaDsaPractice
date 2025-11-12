package java8features;

import java.util.Arrays;

public class CustomException {
    
    static class InvalidNameException extends Exception {
        public InvalidNameException(String message) {
            super(message);
        }
    }
    
    
    public static void validateName(String name) throws InvalidNameException{
    	
    	if(name==null)
    	{
    		throw new InvalidNameException("Name can not be null");
    	}
    	if(name.length()>3)
    	{
    		throw new InvalidNameException("Name can not have length more than 3");
    	}
    }
    public static void main(String[] args) {
        String name = "John";  // Actual name instead of symbols
        
        try {
        	validateName("nullable");
            }
            catch (InvalidNameException e) {
            System.out.println("Validation Error: " + e.getMessage());
            System.out.println("Validation Error: " + Arrays.toString(e.getStackTrace()));
            e.printStackTrace();

        }
    }
}