public class AnnalynsInfiltration {
    //fast attack: knight must be sleeping
    public static boolean canFastAttack(boolean knightIsAwake) {
        return !knightIsAwake;
    }
    //spy attack: atleast one of them is awake
    public static boolean canSpy(boolean knightIsAwake,
                                    boolean archerIsAwake,
                                    boolean prisionerIsAwake){
        return knightIsAwake|| archerIsAwake||prisionerIsAwake;
        
    }

    //signal prisioner:prisioner is awake and archer is sleeping

    public static boolean canSignalPrisoner(boolean archerIsAwake,
                                            boolean prisionerIsAwake){
        return !archerIsAwake && prisionerIsAwake;
    }

    //free prisoner: prisonerisAwake and both are sleeping

    public static boolean canFreePrisoner(boolean knightIsAwake,
                                          boolean archerIsAwake,
                                          boolean prisonerIsAwake,
                                          boolean petDogIsPresent){
    if(petDogIsPresent){
        return !archerIsAwake;
    }
    return  !knightIsAwake && !archerIsAwake && prisonerIsAwake;
 }
}