package BusinessLogic;

import Model.Client;
import Model.Server;
import java.util.List;

public class ShortestTimeStrategy implements Strategy {
    @Override
    public void addClient(List<Server> servers, Client client) {
        Server minServer = servers.get(0);
        int minWaitTime = minServer.getWaitingPeriod();

        for (Server server : servers) {
            if (server.getWaitingPeriod() < minWaitTime) {
                minWaitTime = server.getWaitingPeriod();
                minServer = server;
            }
        }
        minServer.addClient(client);
    }
}