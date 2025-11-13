package patterns.proxy;

public class DisplayClients {

    private ClientsInterface clients;

    public DisplayClients(ClientsInterface clients){
        this.clients = clients;
    }

    public void print(){
        System.out.println("нформация о клиентах:");
        System.out.println("Фамилия Имя Отчество");
        System.out.println("____________________");
        System.out.println(clients.getClients());
    }
}
