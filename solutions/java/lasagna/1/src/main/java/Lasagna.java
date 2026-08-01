public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return 40;
    }
    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int remainingMunite){
        return  40 - remainingMunite;
    }
    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int numberOfLayers){
        int numberOfMinutes = 2*numberOfLayers;
        return numberOfMinutes;
    }
    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int numberOfLayers, int minuteInTheOven){
        int numberOfMinutes = 2*numberOfLayers;
        int totalCookingTime = numberOfMinutes + minuteInTheOven;
        return totalCookingTime;
    }
}
