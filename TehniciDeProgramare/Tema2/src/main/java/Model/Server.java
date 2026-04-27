package Model;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

public class Server implements Runnable{
    private BlockingDeque<Client> clients;
    private AtomicInteger waitingPeriod;
    private volatile boolean isRunning;
    public Server() {
        clients = new LinkedBlockingDeque<>();
        waitingPeriod = new AtomicInteger(0);
        isRunning = true;
    }
    public void addClient(Client client) {
        clients.add(client);
        waitingPeriod.addAndGet(client.getServiceTime());
    }
    @Override
    public void run()
    {
        while(isRunning)
        {
            try {
                Client currentClient=clients.peek();
                if(currentClient!=null)
                {
                    Thread.sleep(1000);
                    currentClient.setServiceTime(currentClient.getServiceTime()-1);
                    waitingPeriod.decrementAndGet();
                    if(currentClient.getServiceTime()==0)
                    {
                        clients.take();
                    }
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    public Client[] getClients()
    {
        Client[] clienti=new Client[clients.size()];
        clients.toArray(clienti);
        return clienti;
    }
    public int getWaitingPeriod()
    {
        return waitingPeriod.get();
    }
    public void stopServer()
    {
        isRunning = false;
    }
}