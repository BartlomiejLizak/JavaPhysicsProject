public class Main {
    int mass;
    double d1;
    double d2;
    int t1;
    int t2;
    double g = 9.81d;
    public void main(String[] args) {

        Main Ball = new Main();
        Ball.mass = 250;
        Ball.d1 = 92.00d;
        Ball.d2 = 122.00d;
        Ball.t1 = 5;
        Ball.t2 = 10;


        System.out.println();
        System.out.println("Weight = " + Weight(Ball.mass) + "N");
        System.out.println("Velocity1 = " + Velocity(Ball.d1, Ball.t1) + "m/s");
        System.out.println("Velocity2 = " + Velocity(Ball.d2,  Ball.t2) + "m/s");
        System.out.println("Acceleration = " + Acceleration(Velocity(Ball.d1,  Ball.t1), Velocity(Ball.d2,  Ball.t2), Ball.t1, Ball.t2));
        System.out.println("Momentum = " + Momentum(Ball.mass,Velocity(Ball.d2,  Ball.t2))+ "m/²");
        System.out.println("Force = " + Force(Ball.mass , (int) Acceleration(Velocity(Ball.d1,  Ball.t1), Velocity(Ball.d2,  Ball.t2), Ball.t1, Ball.t2)) + "N");

        System.out.println("Maximum height of a ball is: " + ((int) Ball.d1 * (int) (Velocity(Ball.d1, Ball.t1) / g)) /2 + " meters");

    }

    public double Velocity(double distance, int time)
    {
        return distance / time;
    }

    public double Acceleration(double velocity1, double velocity2, int time1, int time2){
        return (velocity1 - velocity2) - (time2 - time1);
    }
    public double Momentum(double mass, double velocity)
    {
        return mass * velocity;
    }

    public double Weight(double mass){
        return mass * 9.81;
    }

    public int Force(int mass, int acceleration){
        return mass * acceleration;
    }
}