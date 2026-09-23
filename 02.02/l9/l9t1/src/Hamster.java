public class Hamster extends Pet {

    public Hamster() {
        setPawsCount(4);
    }

    public void hideFood() {
        System.out.println("Вся еда — в щёчках!");
    }

    @Override
    public void giveVoice() {
        System.out.println("Пи-пи-пи!");
    }
}