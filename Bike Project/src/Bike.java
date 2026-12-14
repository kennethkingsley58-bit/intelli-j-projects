public class Bike {

        private boolean power;
        private int speed;
        private int gear;

        public Bike(){
            power = false;
            speed = 0;
            gear = 1;
        }

        public boolean isOn(){
            return power;
        }

        public int getSpeed(){
            return speed;
        }

        public int getGear(){
            return gear;
        }

        public void powerOn(){
            power = true;
        }

        public void powerOff(){
            power = false;
        }

        public void accelerate(){
            speed += gear;
            changeGear();
        }

        public void decelerate(){
            speed = Math.max(0, speed - gear);
            changeGear();
        }

        private void changeGear(){

            if (speed <= 20) {
                gear = 1;
            } else if (speed <= 30) {
                gear = 2;
            } else if (speed <= 40) {
                gear = 3;
            } else {
                gear = 4;
            }
        }

}


