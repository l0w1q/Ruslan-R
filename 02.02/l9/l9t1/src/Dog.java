public class Dog extends Pet {

    public Dog() {
        setPawsCount(4);
    }

    public void bringStick() {
        System.out.println("Принёс палочку, как хороший мальчик!");
    }

    @Override
    public void giveVoice() {
        System.out.println("Гав!");
    }
}