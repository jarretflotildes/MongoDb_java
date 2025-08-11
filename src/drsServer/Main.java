package drsServer;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.bson.Document;
import org.json.simple.JSONArray; 
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.mongodb.client.MongoCollection;


import java.util.Scanner;

public class Main {
	  public static void main(String [] args) throws FileNotFoundException, IOException, ParseException, InterruptedException {
		  
		  MongoDB db = new MongoDB();
		  MongoCollection<Document> songs = db.getMongoCollection();
	      Scanner kb = new Scanner(System.in);
	      String input = "";
	      
	      while(true) {
	    	  System.out.println("Input commands: type 'commands' for all commands");
	    	  input = kb.nextLine();    	  
	    	  
	    	  if(input.equals("commands")) {
	    		  System.out.println("'add' - add song to database");
	    		  System.out.println("'delete' - enter name of song to delete");
	    		  System.out.println("'mod' - modify description of song");
	    		  System.out.println("'q' - quit app");
	    	  }
	    	  

	    	  if(input.equals("add")){
	    		    System.out.println("Enter song name");
					String name = kb.nextLine();
					System.out.println("Enter original name of song");
					String original_name =  kb.nextLine();
					System.out.println("Enter artist name");
					String artist = kb.nextLine();
					System.out.println("Enter album name");
					String album =  kb.nextLine();
					System.out.println("Enter bpm");
					String bpm = kb.nextLine();
					System.out.println("Enter length of song");
					String length =  kb.nextLine();
					System.out.println("Enter description");
					String description =  kb.nextLine();
					System.out.println("Enter guide");
					String guide = kb.nextLine();
					String[] stringMembers = {name,original_name,artist,album,bpm,length,description,guide};
					Document doc = db.makeDocument(stringMembers);
					if(!db.checkDocument(doc, songs)) {
						db.addSong(doc, songs);
					}
			  }
				  
	    	  if(input.equals("delete")) {
	    		  System.out.println("Enter name of song to delete or q to quit");
		    	  input = kb.nextLine();    	 
		    	  if(input.equals("q")) {
		    		  break;
		    	  }
		    	  db.deleteSong(input, songs);
	    	  }
	    	  
	    	  if(input.equals("mod")){
	    		  System.out.println("Enter name of song you want to edit:");
	    		  String name = kb.nextLine();
	    		  System.out.println("Enter new description of song");
	    		  String description = kb.nextLine();
	    		  db.modifyDescription(name, description,db.getMongoCollection());
	    	  }
	    	  
	    	  
	    	  
	    	  if(input.equals("q") || input.equals("quit")) {
	    		  break;
	    	  }
	    	  
	    	  System.out.println();
	      }
	      
	      System.out.println("Exited...");
		  
	//	  db.printCollection(songs);
		  
	  }
/*	  
	  void populate() throws FileNotFoundException, IOException, ParseException, InterruptedException {
		  
		  MongoDB db = new MongoDB();
		  MongoCollection<Document> songs = db.getMongoCollection();
		  
		  JSONParser parser = new JSONParser();
		  JSONArray a = (JSONArray) parser.parse(new FileReader("src/jsons/dancerush_songs.json"));
		  
		  for (Object o : a)
		  {
		    JSONObject song = (JSONObject) o;
		    
		    String name = (String) song.get("name");
		    String original_name = (String) song.get("original_name");
		    String artist = (String) song.get("artist");
		    String album = (String) song.get("album");
		    String length = (String) song.get("length");
		    String description = "description";
		    String guide = "guide";
		    
		    String bpmString;
		    Object bpmObj = song.get("bpm");
		    if (bpmObj instanceof Long) {
		        bpmString = String.valueOf(bpmObj);
		    } else if (bpmObj instanceof JSONArray) {
		        JSONArray bpmArray = (JSONArray) bpmObj;
		        bpmString = bpmArray.get(0) + "-" + bpmArray.get(1);
		    } else {
		        bpmString = "0"; // or handle error case
		    }
		    
		    System.out.println(name);
		    System.out.println(original_name);
		    System.out.println(artist);
		    System.out.println(album);
		    System.out.println(bpmString);
		    System.out.println(length);
		    System.out.println(description);
		    System.out.println(guide);
		    
		    String[] stringMembers = {name,original_name,artist,album,bpmString,length,description,guide};
		    Document doc = db.makeDocument(stringMembers);
		    if(!db.checkDocument(doc, songs)) {
		    	db.addSong(doc, songs);
		    	TimeUnit.SECONDS.sleep(1);
		    }
		    		    
		  }
	  }
*/
}
