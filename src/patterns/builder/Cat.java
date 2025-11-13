package patterns.builder;

public class Cat {
    private String name;
    private String color;
    private int age;
    private boolean hasMaster; //optional
    private boolean hasCollar; // optional

    private Cat(CatBuilder catBuilder){
        this.name = catBuilder.name;
        this.color = catBuilder.color;
        this.age = catBuilder.age;
        this.hasMaster = catBuilder.hasMaster;
        this.hasCollar = catBuilder.hasCollar;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getAge() {
        return age;
    }

    public boolean isHasMaster() {
        return hasMaster;
    }

    public boolean isHasCollar() {
        return hasCollar;
    }

    public static class CatBuilder{

        private String name;
        private String color;
        private int age;
        private boolean hasMaster; //optional
        private boolean hasCollar; // optional

        public CatBuilder(String name, String color, int age){
            this.name = name;
            this.color = color;
            this.age = age;
        }

        public CatBuilder setMaster(boolean hasMaster){
            this.hasMaster = hasMaster;
            return this;
        }

        public CatBuilder setCollar(boolean hasCollar){
            this.hasCollar = hasCollar;
            return this;
        }
        public Cat build(){
            return new Cat(this);
        }

    }



}
