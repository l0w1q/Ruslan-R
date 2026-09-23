public class Spider extends Pet {

    public Spider() {
        setPawsCount(8);
    }

    @Override
    public void giveVoice() {
        System.out.println("Ш-ш-ш!");
    }
}