package Lion;

public class AlartSystem {

    private double feedingRadius;

    public AlartSystem(double feedingRadius) {
        this.feedingRadius = feedingRadius;
    }



    public void checkFeeding(Keeper keeper, Lion lion) {
        double d = lion.getPosition().distance(keeper.getPosition());
        if (d <= feedingRadius) {
            System.out.println("Dangerous");



        }
    }
}
