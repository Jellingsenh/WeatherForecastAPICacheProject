// Joshua Haynes
// Weather forecast finder by zip code
// 14 October 2025
// Maven project, Java 21

package main;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Scanner;

import org.json.JSONObject;
import org.json.JSONTokener;

public class WeatherFinder {
	public static String zipCode;
	public static String query;
	public static String API_KEY;
	public static Map<String, ForecastData> cachedForecasts;

	public static void main(String[] args) {
		Properties prop = new Properties();
		try {
			prop.load(new FileInputStream("src/api.properties"));
			API_KEY = prop.getProperty("key");
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		cachedForecasts = new HashMap<String, ForecastData>();
	    Scanner input = new Scanner(System.in);

		while (true) {
			
			while (true) {
			    System.out.println("Enter a 5 digit zip code: ");
			    String zipInput = input.nextLine();
			    try {
			    	Integer.parseInt(zipInput);
			    	
			    	if (zipInput.length() == 5) {
			    		zipCode = zipInput;
					    query = "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/"+zipCode+"?key="+API_KEY+"";
			    		break;
			    	}
			    } catch (Exception e) {}
			    System.out.println("Invalid entry. Please try again.\n");
			}
			
			if (cachedForecasts.containsKey(zipCode)) {
				
				ForecastData cachedData = cachedForecasts.get(zipCode);
				
				if (System.currentTimeMillis() - cachedData.getTimeFetched() < 1800000) { // 30 mins
					System.out.println("Zipcode " + zipCode + " was fetched less than 30 minutes ago, retreving from the cache.");
					cachedData.displayFromCache();
				} else {
					fetchAndDisplay();
				}
				
			} else {
				fetchAndDisplay();
			}
			
		    System.out.println("\nEnter another zip code? (y/n) ");
		    String exit = input.nextLine();
		    if (exit.equals("n") ) {
		    	System.out.println("Program ended.");
		    	break;
		    }
		}

	}
	
	public static void fetchAndDisplay() {
		try {
			URI uri = new URI(query);
			URL url = uri.toURL();
								
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.connect();

			int responsecode = conn.getResponseCode();
			
			if (responsecode != 200) {
			    throw new RuntimeException("HttpResponseCode: " + responsecode);
			} else {
			    JSONObject forecastDataJson = new JSONObject(new JSONTokener(url.openStream())); 

			    ForecastData forecastData = new ForecastData();
			    forecastData.setTimeFetched(System.currentTimeMillis());
			    
			    JSONObject currentData = forecastDataJson.getJSONObject("currentConditions");
			    forecastData.setTemperature(currentData.get("temp").toString());
			    JSONObject todaysForecast = (JSONObject) forecastDataJson.getJSONArray("days").get(0);
			    forecastData.setMaximumTemperature(todaysForecast.get("tempmax").toString());
			    forecastData.setMinimumTemperature(todaysForecast.get("tempmin").toString());

			    forecastData.setHumidity(currentData.get("humidity").toString());
			    forecastData.setPrecipitation(currentData.get("precip").toString());
			    forecastData.setPrecipitationChance(currentData.get("precipprob").toString());
			    
			    JSONObject day2Forecast = (JSONObject) forecastDataJson.getJSONArray("days").get(1);
			    ForecastData forecastData2 = new ForecastData();
			    forecastData2.setTemperature(day2Forecast.get("temp").toString());
			    forecastData2.setMaximumTemperature(day2Forecast.get("tempmax").toString());
			    forecastData2.setMinimumTemperature(day2Forecast.get("tempmin").toString());
			    forecastData2.setDescription(day2Forecast.get("conditions").toString());
			    forecastData.addToFiveDayForecast(forecastData2);
			    JSONObject day3Forecast = (JSONObject) forecastDataJson.getJSONArray("days").get(2);
			    ForecastData forecastData3 = new ForecastData();
			    forecastData3.setTemperature(day3Forecast.get("temp").toString());
			    forecastData3.setMaximumTemperature(day3Forecast.get("tempmax").toString());
			    forecastData3.setMinimumTemperature(day3Forecast.get("tempmin").toString());
			    forecastData3.setDescription(day3Forecast.get("conditions").toString());
			    forecastData.addToFiveDayForecast(forecastData3);
			    JSONObject day4Forecast = (JSONObject) forecastDataJson.getJSONArray("days").get(3);
			    ForecastData forecastData4 = new ForecastData();
			    forecastData4.setTemperature(day4Forecast.get("temp").toString());
			    forecastData4.setMaximumTemperature(day4Forecast.get("tempmax").toString());
			    forecastData4.setMinimumTemperature(day4Forecast.get("tempmin").toString());
			    forecastData4.setDescription(day4Forecast.get("conditions").toString());
			    forecastData.addToFiveDayForecast(forecastData4);
			    JSONObject day5Forecast = (JSONObject) forecastDataJson.getJSONArray("days").get(4);
			    ForecastData forecastData5 = new ForecastData();
			    forecastData5.setTemperature(day5Forecast.get("temp").toString());
			    forecastData5.setMaximumTemperature(day5Forecast.get("tempmax").toString());
			    forecastData5.setMinimumTemperature(day5Forecast.get("tempmin").toString());
			    forecastData5.setDescription(day5Forecast.get("conditions").toString());
			    forecastData.addToFiveDayForecast(forecastData5);
			    JSONObject day6Forecast = (JSONObject) forecastDataJson.getJSONArray("days").get(5);
			    ForecastData forecastData6 = new ForecastData();
			    forecastData6.setTemperature(day6Forecast.get("temp").toString());
			    forecastData6.setMaximumTemperature(day6Forecast.get("tempmax").toString());
			    forecastData6.setMinimumTemperature(day6Forecast.get("tempmin").toString());
			    forecastData6.setDescription(day6Forecast.get("conditions").toString());
			    forecastData.addToFiveDayForecast(forecastData6);

			    forecastData.setDescription(forecastDataJson.get("description").toString());
			    					    
			    cachedForecasts.put(zipCode, forecastData);
			    
			   forecastData.display();
			}
		} catch (Exception e) {
			System.out.println("Error fetching data for zipcode " + zipCode + ": " + e.getMessage());
		}
	}

}

// Improvements:

// Could use an SQL database for caching instead of a hashmap (more recoverable & scalable that way)

// Could use a frontend script like typescript to make a much prettier user interface that the command line, but then it wouldn't have been in java, and I don't like how Java FX looks.

// Could add a 'clear cache button'.
