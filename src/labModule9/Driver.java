package labModule9;
// Driver class so that we can test the Abstract Factory design pattern
public class Driver {
    public static void main(String[] args) {

        // The Professional outfit
        GarmentFactory professionalFactory = new ProfessionalFactory();
        Top professionalTop = professionalFactory.createTop();
        Pants professionalPants = professionalFactory.createPants();
        Shoes professionalShoes = professionalFactory.createShoes();

        System.out.println("Professional Outfit:");
        professionalTop.wear();
        professionalPants.wear();
        professionalShoes.wear();
        System.out.println();

        // The Casual outfit
        GarmentFactory casualFactory = new CasualFactory();
        Top casualTop = casualFactory.createTop();
        Pants casualPants = casualFactory.createPants();
        Shoes casualShoes = casualFactory.createShoes();

        System.out.println("Casual Outfit:");
        casualTop.wear();
        casualPants.wear();
        casualShoes.wear();
        System.out.println();

        // The Party outfit
        GarmentFactory partyFactory = new PartyFactory();
        Top partyTop = partyFactory.createTop();
        Pants partyPants = partyFactory.createPants();
        Shoes partyShoes = partyFactory.createShoes();

        System.out.println("Party Outfit:");
        partyTop.wear();
        partyPants.wear();
        partyShoes.wear();
    }
}