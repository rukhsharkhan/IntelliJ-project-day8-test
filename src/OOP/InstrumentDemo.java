
package OOP;

abstract class Instrument {
    private final String name;
    Instrument(String name) {
        this.name = name;
    }
    abstract String play();
    String describe() {
        return name + " produces " + play() + " sound.";
    }
}
class Guitar extends Instrument {
    Guitar() {
        super("Electric Guitar");
    }
    @Override
    String play() {
        return "Electronic String";
    }
}
class Piano extends Instrument {
    Piano() {
        super("Piano");
    }
    @Override
    String play() {
        return "Melodious";
    }
}
class Drum extends Instrument {
    Drum() {
        super("Drum");
    }

    @Override
    String play() {
        return "Beating";
    }
}
public class InstrumentDemo {
    public static void main(String[] args) {

        Instrument[] instruments = {new Guitar(), new Piano(), new Drum()};

        for (Instrument n : instruments) {
            System.out.println(n.describe());
        }
    }
}
