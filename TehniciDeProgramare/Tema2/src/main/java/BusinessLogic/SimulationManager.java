package BusinessLogic;

import Model.Client;
import Model.Server;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.swing.*;

public class SimulationManager implements Runnable {
    private int timeLimit;
    private int maxProcessingTime;
    private int minProcessingTime;
    private int minArrivalTime;
    private int maxArrivalTime;
    private int numberOfServices;
    private int numberOfClients;
    private Scheduler scheduler;
    private List<Client> clients;
    private double totalServiceTime = 0;
    private double totalWaitingTime = 0;
    private int peakHour = 0;
    private int maxClientsInSystem = 0;
    private JTextArea logArea;

    public SimulationManager(int timeLimit, int maxProcessingTime, int minProcessingTime, int minArrivalTime, int maxArrivalTime, int numberOfServices, int numberOfClients, SelectionPolicy policy, JTextArea logArea) {
        this.timeLimit = timeLimit;
        this.maxProcessingTime = maxProcessingTime;
        this.minProcessingTime = minProcessingTime;
        this.minArrivalTime = minArrivalTime;
        this.maxArrivalTime = maxArrivalTime;
        this.numberOfServices = numberOfServices;
        this.numberOfClients = numberOfClients;
        this.logArea = logArea;
        scheduler = new Scheduler(numberOfServices);
        scheduler.changeStrategy(policy);
        clients = new ArrayList<>();
        generateNRandomClients();
    }

    private void generateNRandomClients() {
        Random random = new Random();
        for (int i = 1; i <= numberOfClients; i++) {
            int processingTime = random.nextInt(maxProcessingTime - minProcessingTime + 1) + minProcessingTime;
            int arrivalTime = random.nextInt(maxArrivalTime - minArrivalTime + 1) + minArrivalTime;
            totalServiceTime += processingTime;
            clients.add(new Client(i, arrivalTime, processingTime));
        }
        Collections.sort(clients, new Comparator<Client>() {
            @Override
            public int compare(Client c1, Client c2) {
                return Integer.compare(c1.getArrivalTime(), c2.getArrivalTime());
            }
        });
    }

    @Override
    public void run() {
        int currentTime = 0;
        while (currentTime < timeLimit) {
            StringBuilder stepLog = new StringBuilder();

            stepLog.append("Time: ").append(currentTime).append("\n");

            Iterator<Client> iterator = clients.iterator();
            while (iterator.hasNext()) {
                Client client = iterator.next();
                if (client.getArrivalTime() == currentTime) {

                    int minWait = scheduler.getServers().get(0).getWaitingPeriod();
                    for (Server s : scheduler.getServers()) {
                        if (s.getWaitingPeriod() < minWait) {
                            minWait = s.getWaitingPeriod();
                        }
                    }
                    totalWaitingTime += minWait;

                    scheduler.dispatchClient(client);
                    iterator.remove();
                }
            }

            stepLog.append("Waiting clients: ");
            for (Client client : clients) {
                stepLog.append(client.toString()).append(" ");
            }
            stepLog.append("\n");

            int queueNumber = 1;
            for (Server server : scheduler.getServers()) {
                stepLog.append("Queue: ").append(queueNumber).append(": ");
                Client[] clientsInQueue = server.getClients();
                if (clientsInQueue.length == 0) {
                    stepLog.append("Closed\n");
                } else {
                    for (Client c : clientsInQueue) {
                        stepLog.append(c.toString()).append(" ");
                    }
                    stepLog.append("\n");
                }
                queueNumber++;
            }
            stepLog.append("------------------------------------------------\n");

            int currentClientsInSystem = 0;
            for (Server server : scheduler.getServers()) {
                currentClientsInSystem += server.getClients().length;
            }
            if (currentClientsInSystem > maxClientsInSystem) {
                maxClientsInSystem = currentClientsInSystem;
                peakHour = currentTime;
            }

            final String finalLog = stepLog.toString();
            SwingUtilities.invokeLater(() -> logArea.append(finalLog));

            currentTime++;

            boolean allQueuesEmpty = true;
            for (Server server : scheduler.getServers()) {
                if (server.getClients().length > 0) {
                    allQueuesEmpty = false;
                    break;
                }
            }
            if (clients.isEmpty() && allQueuesEmpty) {
                break;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        scheduler.stopAllServers();
        double averageServiceTime = totalServiceTime / numberOfClients;
        double averageWaitingTime = totalWaitingTime / numberOfClients;

        String finishMsg = "Simulation finished\n" + "Average Service Time: " + averageServiceTime + "\n" + "Average Waiting Time: " + averageWaitingTime + "\n" + "Peak Hour: " + peakHour + "\n";

        SwingUtilities.invokeLater(() -> logArea.append(finishMsg));
    }
}