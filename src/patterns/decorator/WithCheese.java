package patterns.decorator;

public class WithCheese extends ShawarmaDecorator{
    public WithCheese(Shawarma shawarma){
        super(shawarma, "с сыром", 40);
    }
}
