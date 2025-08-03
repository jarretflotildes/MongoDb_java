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

public class Main {
	  public static void main(String [] args) throws FileNotFoundException, IOException, ParseException, InterruptedException {
		  
		  MongoDB db = new MongoDB();
		  MongoCollection<Document> songs = db.getMongoCollection();
		  
		  JSONParser parser = new JSONParser();
		  JSONArray a = (JSONArray) parser.parse(new FileReader("src/jsons/dancerush_songs.json"));
		  
		  db.getCollection("songs").drop();

		  for (Object o : a)
		  {
		    JSONObject song = (JSONObject) o;

		    String name = (String) song.get("name");
		    String description = (String) song.get("description");
		    String guide = (String) song.get("guide");
		    
		    System.out.println(name);
		    System.out.println(description);
		    System.out.println(guide);
		    
		    String[] members = {name,description,guide};
		    Document doc = db.makeDocument(members);
		    db.addSong(doc, songs);
		    
		    TimeUnit.SECONDS.sleep(1);
		    
		  }
		  
		  
//		  db.printCollection(songs);
		  
	  }

}
