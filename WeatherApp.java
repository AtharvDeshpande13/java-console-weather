import java.util.Scanner;

public class WeatherApp{
    public static void main(String[] args){
        String ch;
        Scanner sc = new Scanner(System.in);
        Weather[] cities = {
            new Weather("Bengaluru",24.5,"Cloudy"),
            new Weather("Mumbai",30.0,"Humid"),
            new Weather("Delhi",18.0,"Foggy")
        };
        do{
            showMenu();
            System.out.println("Enter your choice :");
            ch = sc.nextLine();
            switch(ch){
                case "1":
                    System.out.println("Enter city name : ");
                    String name = sc.nextLine().trim();
                    Weather result = findCity(cities,name);
                    if(result != null){
                        result.display();
                    }
                    else{
                        System.out.println("City not found");
                    }
                    break;
                case "2":
                    System.out.println("The available cities are : ");
                    for(int i=0;i<cities.length;i++){
                        cities[i].display();
                    }
                    break;
                case "3" :
                    System.out.println("Exiting Weather App ...");
                    break;
                default :
                    System.out.println("Invalid choice ");

            }

        }while(!ch.equals("3"));

    }

    static void showMenu(){
        System.out.println("Choose : ");
        System.out.println("1. Search city ");
        System.out.println("2. List all cities");
        System.out.println("3. Exit");
    }

    static Weather findCity(Weather[] list, String name){
        for(int i=0;i<list.length;i++){
            if(list[i].city.equalsIgnoreCase(name)){
                return list[i];// match found stop here
            }

        }
        return null;//checked every city 
    }
}