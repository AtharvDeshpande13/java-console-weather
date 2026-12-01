public class Weather {
    String city;
    double temperature;
    String condition;

    Weather(String city, double temperature, String condition){
        this.city = city;
        this.temperature = temperature;
        this.condition = condition;
    }
    
    void display(){
        System.out.println("---WEATHER UPDATED---");
        System.out.println("City : "+city);
        System.out.println("Temperature : "+temperature);
        System.out.println("Conditions : "+condition);
    }
}
