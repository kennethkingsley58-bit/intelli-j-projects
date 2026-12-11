public class BikeTest {


        @Test

        public void bikeIsOffWhenCreated() {
            Bike bike = new Bike();

            assertFalse(bike.isOn());
        }
//
//        @Test
//        public void bikeCanBeTurnedOn() {
//            Bike bike = new Bike();
//
//            bike.powerOn();
//
//            assertTrue(bike.isOn());
//        }
//
//        @Test
//        public void bikeCanBeTurnedOff() {
//            Bike bike = new Bike();
//
//            bike.powerOn();
//            bike.powerOff();
//
//            assertFalse(bike.isOn());
//        }
//
//        @Test
//        public void bikeStartsWithSpeedZero() {
//            Bike bike = new Bike();
//
//            assertEquals(0, bike.getSpeed());
//        }
//
//        @Test
//        public void bikeStartsInGearOne() {
//            Bike bike = new Bike();
//
//            assertEquals(1, bike.getGear());
//        }
//
//        @Test
//        public void bikeAcceleratesInGearOne() {
//            Bike bike = new Bike();
//
//            bike.accelerate();
//
//            assertEquals(1, bike.getSpeed());
//        }
//
//        @Test
        public void bikeChangesToGearTwo() {
            Bike bike = new Bike();

            for (int i = 0; i < 21; i++) {
                bike.accelerate();
            }

            assertEquals(21, bike.getSpeed());
            assertEquals(2, bike.getGear());
        }

        @Test
        public void bikeChangesToGearThree() {
            Bike bike = new Bike();

            for (int i = 0; i < 31; i++) {
                bike.accelerate();
            }

            assertEquals(31, bike.getSpeed());
            assertEquals(3, bike.getGear());
        }

        @Test
        public void bikeChangesToGearFour() {
            Bike bike = new Bike();

            for (int i = 0; i < 41; i++) {
                bike.accelerate();
            }

            assertEquals(41, bike.getSpeed());
            assertEquals(4, bike.getGear());
        }

        @Test
        public void bikeDeceleratesAccordingToCurrentGear() {
            Bike bike = new Bike();

            for (int i = 0; i < 41; i++) {
                bike.accelerate();
            }

            bike.decelerate();

            assertEquals(37, bike.getSpeed());
            assertEquals(3, bike.getGear());
        }

        @Test
        public void bikeDoesNotHaveNegativeSpeed() {
            Bike bike = new Bike();

            bike.decelerate();

            assertEquals(0, bike.getSpeed());
        }

        @Test
        public void bikeChangesGearWhenDecelerating() {
            Bike bike = new Bike();

            for (int i = 0; i < 21; i++) {
                bike.accelerate();
            }

            bike.decelerate();

            assertEquals(19, bike.getSpeed());
            assertEquals(1, bike.getGear());
        }
    }

}
