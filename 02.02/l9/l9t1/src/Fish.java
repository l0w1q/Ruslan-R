public class Fish extends Pet {

    public Fish() {
        setPawsCount(0);
    }

    @Override
    public void giveVoice() {
        System.out.println("Буль-буль!");
    }
}