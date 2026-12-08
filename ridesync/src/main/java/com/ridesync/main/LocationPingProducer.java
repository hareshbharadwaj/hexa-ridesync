package com.ridesync.main;

import com.ridesync.entity.LocationPing;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class LocationPingProducer implements Runnable {
    private final int driverId;
    private final BlockingQueue<LocationPing> queue;
    private volatile boolean running = true;
    private double latitude;
    private double longitude;
    private final Random random = new Random();

    public LocationPingProducer(int driverId, double startLat, double startLng, BlockingQueue<LocationPing> queue) {
        this.driverId = driverId;
        this.latitude = startLat;
        this.longitude = startLng;
        this.queue = queue;
    }
    public void stop() { running = false; }
    @Override public void run() {
        while (running) {
            try {
                latitude += (random.nextDouble() - 0.5) * 0.002;
                longitude += (random.nextDouble() - 0.5) * 0.002;
                queue.offer(new LocationPing(0, driverId, latitude, longitude, LocalDateTime.now()));
                Thread.sleep(2000 + random.nextInt(1001));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
