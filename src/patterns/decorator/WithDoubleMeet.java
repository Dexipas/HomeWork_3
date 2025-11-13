package patterns.decorator;

public class WithDoubleMeet extends ShawarmaDecorator{
    public WithDoubleMeet(Shawarma shawarma){
        super(shawarma,"с двойным мясом", 90);
    }
}
