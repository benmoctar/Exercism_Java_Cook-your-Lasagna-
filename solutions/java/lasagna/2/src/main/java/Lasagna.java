public class Lasagna {
    
    public int expectedMinutesInOven(){
        return 40;
    }
    
    public int remainingMinutesInOven(int remainingMunite){
        return  expectedMinutesInOven() - remainingMunite;
    }
    
    public int preparationTimeInMinutes(int numberOfLayers){
        int numberOfMinutes = 2*numberOfLayers;
        return numberOfMinutes;
    }
   
    public int totalTimeInMinutes(int numberOfLayers, int minuteInTheOven){
        int totalCookingTime = preparationTimeInMinutes(numberOfLayers) + minuteInTheOven;
        return totalCookingTime;
    }
}
