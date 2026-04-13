package labModule9;
//The Main design pattern is here
//Every factory that implements this interface creates matching top, pants, shoes
public interface GarmentFactory {
    Top createTop();
    Shoes createShoes();
    Pants createPants();
}
