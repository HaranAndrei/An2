package BusinessLogic;

import Model.Client;
import Model.Server;
import java.util.List;

public class ShortestQueueStrategy implements Strategy {
    @Override
    public void addClient(List<Server> servers, Client client) {
        Server minServer = servers.get(0);
        int minSize = minServer.getClients().length;

        for (Server server : servers) {
            if (server.getClients().length < minSize) {
                minSize = server.getClients().length;
                minServer = server;
            }
        }
        minServer.addClient(client);
    }
}