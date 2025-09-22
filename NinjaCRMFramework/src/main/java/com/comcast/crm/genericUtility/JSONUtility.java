package com.comcast.crm.genericUtility;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JSONUtility {
	public String getDataFromJSON(String key) throws Throwable, Throwable, Throwable {
		//Step 1: Read data from JSON
		JSONParser parser= new JSONParser();
		Object obj = parser.parse("./ConfigureAppData/commondata.json");
		
		//Change the Java Object into JSON file --Down Casting
		JSONObject jobj=(JSONObject)obj;
		String data = (String)jobj.get(key);
		return data;
	}
}
