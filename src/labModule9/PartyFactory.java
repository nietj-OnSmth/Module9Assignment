package labModule9;
// The factory for party garment
public class PartyFactory implements GarmentFactory{
    // This factory only creates party products
    @Override
    public Top createTop() {
        return new PartyTop();
    }
    @Override
    public Pants createPants() {
        return new PartyPants();
    }
    @Override
    public Shoes createShoes() {
        return new PartyShoes();
    }
}
