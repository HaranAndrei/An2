package BusinessLogic;

import Model.Client;
import Model.Server;

import java.util.ArrayList;
import java.util.List;
public class Scheduler {
    private List <Server> servers;
    private int maxServers;
    private List<Thread> threads;
    private Strategy strategy;
    public Scheduler(int maxServers) {
        this.maxServers = maxServers;
        this.servers = new ArrayList<>();
        this.threads = new ArrayList<>();
        this.strategy = new ShortestTimeStrategy();
        for(int i = 0; i < maxServers; i++)
        {
            Server server=new Server();
            servers.add(server);
            Thread t=new Thread(server);
            threads.add(t);
            t.start();
        }
    }
    public void changeStrategy(SelectionPolicy policy) {
        if (policy == SelectionPolicy.SHORTEST_QUEUE) {
            strategy = new ShortestQueueStrategy();
        }
        if (policy == SelectionPolicy.SHORTEST_TIME) {
            strategy = new ShortestTimeStrategy();
        }
    }
    public void dispatchClient(Client client)
    {
        strategy.addClient(servers, client);
    }
    public List<Server> getServers()
    {
        return servers;
    }
    public void stopAllServers()
    {
        for(Server server:servers)
        {
            server.stopServer();
        }
    }

    public int getMaxServers() {
        return maxServers;
    }

    public void setMaxServers(int maxServers) {
        this.maxServers = maxServers;
    }

    public void setServers(List<Server> servers) {
        this.servers = servers;
    }
}
