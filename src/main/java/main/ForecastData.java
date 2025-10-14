// Joshua Haynes
// Weather forecast finder by zip code
// 14 October 2025
// Maven project, Java 21

package main;

import java.util.ArrayList;
import java.util.List;

public class ForecastData {
	private String temperature;
	private String maximumTemperature;
	private String minimumTemperature;	
	private String feelsLike;
		
	private String humidity;
	private String precipitation;
	private String precipitationChance;
	
	private String description;
	
	private List<ForecastData> fiveDay = new ArrayList<ForecastData>();
	
	private long timeFetched;
	
	public ForecastData() {}
	
	public void display() {
		System.out.println("\nTemperature: "+getTemperature()+"F (High: "+getMaximumTemperature()+", Low: "+getMinimumTemperature()+")");
		System.out.println(getDescription());
		System.out.println("Humidity: " + getHumidity());
		
		if (getPrecipitation().equals("0.0")) {
			System.out.println("Chance of rain: " + getPrecipitationChance()+"%");
		} else {
			System.out.println("Precipitation ammount: " + getPrecipitation()+"%");
		}
				
		System.out.println("\n5 day forecast:");
		System.out.println("Tomorrow: "+fiveDay.get(0).getDescription()+". Low of "+fiveDay.get(0).getMinimumTemperature()+"F, High of "+fiveDay.get(0).getMaximumTemperature()+"F.");
		System.out.println("2 days out: "+fiveDay.get(1).getDescription()+". Low of "+fiveDay.get(1).getMinimumTemperature()+"F, High of "+fiveDay.get(1).getMaximumTemperature()+"F.");
		System.out.println("3 days out: "+fiveDay.get(2).getDescription()+". Low of "+fiveDay.get(2).getMinimumTemperature()+"F, High of "+fiveDay.get(2).getMaximumTemperature()+"F.");
		System.out.println("4 days out: "+fiveDay.get(3).getDescription()+". Low of "+fiveDay.get(3).getMinimumTemperature()+"F, High of "+fiveDay.get(3).getMaximumTemperature()+"F.");
		System.out.println("5 days out: "+fiveDay.get(4).getDescription()+". Low of "+fiveDay.get(4).getMinimumTemperature()+"F, High of "+fiveDay.get(4).getMaximumTemperature()+"F.");
	}
	
	public void displayFromCache() {
		display();
		System.out.println("\n[Retrieved from cache]");
	}
	
	public String getTemperature() {
		return temperature;
	}

	public void setTemperature(String temperature) {
		this.temperature = temperature;
	}

	public long getTimeFetched() {
		return timeFetched;
	}

	public void setTimeFetched(long timeFetched) {
		this.timeFetched = timeFetched;
	}

	public String getMaximumTemperature() {
		return maximumTemperature;
	}

	public void setMaximumTemperature(String maximumTemperature) {
		this.maximumTemperature = maximumTemperature;
	}

	public String getMinimumTemperature() {
		return minimumTemperature;
	}

	public void setMinimumTemperature(String minimumTemperature) {
		this.minimumTemperature = minimumTemperature;
	}

	public String getHumidity() {
		return humidity;
	}

	public void setHumidity(String humidity) {
		this.humidity = humidity;
	}

	public String getPrecipitation() {
		return precipitation;
	}

	public void setPrecipitation(String precipitation) {
		this.precipitation = precipitation;
	}

	public String getPrecipitationChance() {
		return precipitationChance;
	}

	public void setPrecipitationChance(String precipitationChance) {
		this.precipitationChance = precipitationChance;
	}

	public String getFeelsLike() {
		return feelsLike;
	}

	public void setFeelsLike(String feelsLike) {
		this.feelsLike = feelsLike;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<ForecastData> getFiveDay() {
		return fiveDay;
	}

	public void setFiveDay(List<ForecastData> fiveDay) {
		this.fiveDay = fiveDay;
	}
	
	public void addToFiveDayForecast(ForecastData dayData) {
		this.fiveDay.add(dayData);
	}
}
