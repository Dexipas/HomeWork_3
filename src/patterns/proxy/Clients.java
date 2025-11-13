package patterns.proxy;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Clients implements ClientsInterface {

    private String source = "C:\\Users\\D E X I P A S\\IdeaProjects\\HomeWork_3\\src\\patterns\\proxy\\clients.txt";

    @Override
    public String getClients() {
        String clients = "";
        try{
            clients = Files.readString(Paths.get(source));
        } catch (IOException e){
            System.out.println(e.getMessage());
        }
        return clients;
    }
}
