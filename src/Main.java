import patterns.adapter.Charger;
import patterns.adapter.PhoneCharger;
import patterns.adapter.PowerAdapter;
import patterns.adapter.PowerSocket;
import patterns.chainOfResponsibility.*;
import patterns.decorator.*;
import patterns.proxy.Clients;
import patterns.proxy.ClientsProxy;
import patterns.proxy.DisplayClients;
import patterns.strategy.*;
import patterns.builder.*;

public class Main {
    public static void main(String[] args) {

        // Паттерн "Стратегия"
        System.out.println("Паттерн \"Стратегия\"");
        PaymentTerminal paymentTerminal = new PaymentTerminal(new MIRStrategy());
        paymentTerminal.pay(1000);
        paymentTerminal.setPayStrategy(new SBPStrategy());
        paymentTerminal.pay(300);
        paymentTerminal.setPayStrategy(new CashStrategy());
        paymentTerminal.pay(655.50);
        System.out.println("Итого на счете: " + paymentTerminal.getAccount() + " руб.");

        System.out.println();

        //Паттерн "Цепочка обязанностей"
        System.out.println("Паттерн \"Цепочка обязанностей\"");
        Logger infoLogger = new InfoLogger();
        Logger warningLogger = new WarningLogger();
        Logger errorLogger = new ErrorLogger();
        infoLogger.setNext(warningLogger);
        warningLogger.setNext(errorLogger);
        infoLogger.messageHandler("Производится чтение файла.","INFO");
        infoLogger.messageHandler("Процесс чтение занимает слишком много времени.","WARNING");
        infoLogger.messageHandler("Недостаток памяти. Куча переполнена.","ERROR");

        System.out.println();

        // Паттерн "Билдер"
        System.out.println("Паттерн \"Билдер\"");
        Cat cat = new Cat.CatBuilder("Василий","Черный",6).setMaster(true).setCollar(false).build();
        System.out.println("Имя кота: " + cat.getName()+"; Цвет: " + cat.getColor()+"; Возраст: " + cat.getAge()+".");
        System.out.println("Имеет ли хозяина? ");
        if(cat.isHasMaster()) System.out.println("Да");
            else System.out.println("Нет");
        System.out.println("Есть ли ошейник? ");
        if(cat.isHasCollar()) System.out.println("Да");
        else System.out.println("Нет");

        System.out.println();

        // Паттерн "Прокси"
        System.out.println("Паттерн \"Прокси\"");
        ClientsProxy clientsProxy = new ClientsProxy(new Clients());
        DisplayClients displayClients = new DisplayClients(clientsProxy);
        displayClients.print();

        System.out.println();

        // Паттерн "Декоратор"
        System.out.println("Паттерн \"Декоратор\"");
        Shawarma lebaneseShawarma = new LebaneseShawarma();
        lebaneseShawarma = new WithCheese(lebaneseShawarma);
        lebaneseShawarma = new WithSalad(lebaneseShawarma);
        System.out.println(lebaneseShawarma.getDescription() + "; Цена: "+lebaneseShawarma.getCost()+" руб.;");
        Shawarma usualShawarma = new UsualShawarma();
        usualShawarma = new WithDoubleMeet(usualShawarma);
        System.out.println(usualShawarma.getDescription() + "; Цена: "+usualShawarma.getCost()+" руб.;");

        System.out.println();

        // Паттерн "Адаптер"
        System.out.println("Паттерн \"Адаптер\"");
        Charger phoneCharger = new PhoneCharger();
        Charger powerAdapter = new PowerAdapter(new PowerSocket());
        if (powerAdapter.charge() == phoneCharger.charge())
            System.out.println("Зарядка в "+powerAdapter.charge()+" вольт пошла");


    }
}