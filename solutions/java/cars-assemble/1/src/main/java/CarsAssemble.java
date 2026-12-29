public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        if (speed <=4 && speed>=1){
            return speed*221;
        }
        else if(speed>=5 && speed <=8){
            return speed*221*90.0/100;
        }
        else if(speed ==9){
            return speed*221*80.0/100;
        }
        else if(speed ==10){
            return speed*221*77.0/100;
        }
        return 0;
    }

    public double workingItemsPerMinute(int speed){
        return (int)(productionRatePerHour(speed)/60);
    }
 
}
