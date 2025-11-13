package patterns.proxy;

public class ClientsProxy implements ClientsInterface {
    private Clients clients;
    private String clientsCache;

    public ClientsProxy(Clients clients){
        this.clients = clients;
    }

    @Override
    public String getClients() {
        if(clientsCache == null){
            clientsCache = clients.getClients();
        }
        return clientsCache;
    }
}
