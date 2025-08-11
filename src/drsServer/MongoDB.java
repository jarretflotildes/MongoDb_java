package drsServer;

import org.bson.BasicBSONObject;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.json.JSONObject;

import com.mongodb.*;
import static com.mongodb.client.model.Filters.*;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoIterable;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

import java.util.*;


public class MongoDB {
	
	private String MONGODB_URI= System.getenv("MONGODB_URI");
	private MongoClient mongoClient;
	private MongoDatabase db;
	private MongoCollection<Document> songs;
	
	//Note: check if current IP address is listed in access database 
	public MongoDB() {
		ConnectionString cs = new ConnectionString(MONGODB_URI);
		MongoClientSettings settings = MongoClientSettings.builder()
		    	.applyConnectionString(cs)
		    	.build();
		this.mongoClient = MongoClients.create(settings);
		this.db = mongoClient.getDatabase("DRS");
		this.songs = db.getCollection("songs");
		
	}
	
	public MongoCollection<Document> getMongoCollection(){
		return songs;
	}
	
	
	//Print entire collection
	public static void printCollection(MongoCollection<Document> coll) {
		
		FindIterable<Document> documents = coll.find();
		Iterator<Document> it = documents.iterator();
		while(it.hasNext()) {
			Document doc = it.next();
			System.out.println(doc.toJson());
		}
	}
	
	//Ways to print a document from a collection
	private static void printDocuments(MongoCollection<Document> coll) {
		FindIterable<Document> documents = coll.find();
		Iterator<Document> it = documents.iterator();
		if(!it.hasNext()) {
			return;
		}
		System.out.println("---Document toString()---");
		System.out.println(it.next().toString());
		System.out.println();
		
		System.out.println("---Document toJson()---");
		System.out.println(it.next().toJson());
		System.out.println();
		
		System.out.println("---Document to JSONObj then toString()---");
		JSONObject documentJSON = new JSONObject(it.next().toJson());
		System.out.println(documentJSON.toString());
		System.out.println();
		
	}
	
	//Create document from String array
	public static Document makeDocument(String[] member) {
		return new Document("name", member[0]).append("original_name", member[1])
				.append("artist", member[2]).append("album", member[3])
				.append("bpm", member[4]).append("length", member[5])
				.append("description", "").append("guide","")
				;
	}
	/*
	//Update a document in a collection
	private static void updateTeam(MongoCollection<Document> coll) {
		FindIterable<Document> documents = coll.find();
		Iterator<Document> it = documents.iterator();
		while(it.hasNext()) {
			Document doc = it.next();
			JSONObject docJSON = new JSONObject(doc.toJson());
			String username = docJSON.getString("username");
			
			coll.updateOne(eq("username", username),  new Document("$set", new Document("role", newRole)));
		}
	}*/
	
	private static void clearCollection(MongoCollection<Document> coll) {
		coll.deleteMany(new Document());
	}
	
	public static void addSong(Document doc,MongoCollection<Document> coll) {
		
		if(checkDocument(doc,coll)==false) {
			coll.insertOne(doc);
			System.out.println("Added song!");
		} else {
			System.out.println("Already exists!");
		}
		
	}	
	public static boolean checkDocument(Document check,MongoCollection<Document> coll) {
		
		String comparator = "name";
		
		FindIterable<Document> documents = coll.find();
		Iterator<Document> it = documents.iterator();
		
		boolean exists = false;
		
		while(it.hasNext()) {
			Document doc = it.next();
			if((doc.get(comparator).equals(check.get(comparator)))) {		
				exists = true;
				break;
			}			
		}
		
		return exists;
		
	}
	
	public static boolean deleteSong(String name,MongoCollection<Document> coll) {
		boolean deleted = false;
		Document foundDocument = coll.find(Filters.eq("name",name)).first();
		if(foundDocument == null) {
			System.out.println("Song does not exist!");
		} else {
			coll.deleteOne(foundDocument);
			System.out.println("Deleted song! " + foundDocument.get("name"));
			deleted = true;
		}
		return deleted;
	}
	
	public static boolean modifyDescription(String name, String description,MongoCollection<Document> coll) {
		boolean modified = false;

		Document foundDocument = coll.find(Filters.eq("name",name)).first();
		if(foundDocument == null) {
			System.out.println("Song does not exist!");
		} else {
			Bson update = Updates.set("description", description);
			coll.updateOne(foundDocument,update);
			System.out.println("Updated!");
			modified = true;
		}
		
		return modified;
		
	}
	
}
