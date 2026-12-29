public class Lasagna {

    // expectedMinutesInOven() method
   public int expectedMinutesInOven() {
        return 40;
    }

    // remainingMinutesInOven() method
    public int remainingMinutesInOven(int minutesInOven) {
        return expectedMinutesInOven() - minutesInOven;
    }

    // preparationTimeInMinutes() method
    public int preparationTimeInMinutes(int numberOfLayers) {
        return numberOfLayers * 2;
    }

    // totalTimeInMinutes() method
    public int totalTimeInMinutes(int numberOfLayers, int minutesInOven) {
        return preparationTimeInMinutes(numberOfLayers) + minutesInOven;
    }
}