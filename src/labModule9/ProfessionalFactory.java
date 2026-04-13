package labModule9;
//The factory for professional garments
public class ProfessionalFactory implements GarmentFactory {
    // The factory here only creates professional outfits
    @Override
    public Top createTop() {
        return new ProfessionalTop();
    }
    @Override
    public Pants createPants() {
        return new ProfessionalPants();
    }
    @Override
    public Shoes createShoes() {
        return new ProfessionalShoes();
    }
}
