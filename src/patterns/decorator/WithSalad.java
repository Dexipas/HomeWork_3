package patterns.decorator;

public class WithSalad extends ShawarmaDecorator{
    public WithSalad(Shawarma shawarma){
        super(shawarma, "с салатом", 60);
    }
}
