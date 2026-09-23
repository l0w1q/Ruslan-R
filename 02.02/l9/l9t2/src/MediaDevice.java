public class MediaDevice implements Playable {
    private String name;

    public MediaDevice(String name) {
        this.name = name;
    }

    @Override
    public void play() {
        System.out.println("Воспроизведение на устройстве: " + name);
    }

    @Override
    public void stop() {
        System.out.println("Остановка воспроизведения на: " + name);
    }
}