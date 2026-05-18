package businessLayer;

import dataAccessLayer.ClientDA;
import model.Client;
import java.util.List;

public class ClientService {
    private final ClientDA clientDA = new ClientDA();

    public List<Client> getAllClients() {
        return clientDA.getAllClients();
    }

    public void addClient(Client c) {
        clientDA.addClient(c);
    }

    public void updateClient(Client c) {
        clientDA.updateClient(c);
    }

    public void removeClient(int id) {
        clientDA.removeClient(id);
    }

    public Client getClientById(int id) {
        return clientDA.getClientById(id);
    }
}