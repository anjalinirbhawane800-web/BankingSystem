package com.bank.util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerUtil {
 private  static final String File_PATH= "./logs/application.log";
  
 public static void log(String level,String message) {
	 try(FileWriter writer= new FileWriter(File_PATH, true)){
		 
		 writer.write(LocalDateTime.now()+ "[" +level + "]" + message + System.lineSeparator()+"\n");
		 System.out.println("LOG WRITTEN : " + message );
	 } catch (IOException e) {
	
		e.printStackTrace();
	}
 }
}
