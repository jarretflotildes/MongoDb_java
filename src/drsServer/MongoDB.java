package drsServer;

import org.bson.BasicBSONObject;
import org.bson.Document;
import org.json.JSONObject;

import com.mongodb.*;
import static com.mongodb.client.model.Filters.*;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoIterable;

import java.util.*;


public class MongoDB {
	
	private String MONGODB_URI="mongodb+srv://user:AYb27hzPpvHQRvwq@cluster0.oof0fke.mongodb.net/?retryWrites=true&w=majority&appName=Cluster0";
	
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
		return new Document("name", member[0])
				.append("description", member[1]).append("guide", member[2]);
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
		
//		if(checkCustomer(doc,coll)==false) {
//			Document memberDoc = makeDocument(doc);
			coll.insertOne(doc);
//		}
		
	}	
/*	
	public static boolean checkCustomer(Customer customer,MongoCollection<Document> coll) {
		
		Document memberDoc = makeDocument(customer.getMongoString());
		FindIterable<Document> documents = coll.find();
		Iterator<Document> it = documents.iterator();
		
		boolean isCustomer = false;
		
		while(it.hasNext()) {
			Document doc = it.next();
			if((doc.get("username").equals(memberDoc.get("username"))) &&
				doc.get("password").equals(memberDoc.get("password"))) {		
				isCustomer = true;
				break;
			}			
		}
		
		return isCustomer;
		
	}
	
*/
}
