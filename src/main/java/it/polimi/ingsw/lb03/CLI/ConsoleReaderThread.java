package it.polimi.ingsw.lb03.CLI;

import it.polimi.ingsw.lb03.utils.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicReference;

public class ConsoleReaderThread extends Thread {
    private final BufferedReader br;
    private AtomicReference<String> input;
    private boolean stop = false;

    public ConsoleReaderThread(AtomicReference<String> input) {
        this.input = input;
        br = new BufferedReader(new InputStreamReader(System.in));
    }

    public void stopReading() {
        this.stop = true;
    }

    public void run() {
        try {
            while (!br.ready()) {
                if (stop) {
                    input.set(null);
                    return;
                }
                Thread.sleep(200);
            }
            input.set(br.readLine());
        } catch (IOException e) {
            Logger.log.Error("Error reading from console");
        } catch (InterruptedException e) {
            Logger.log.Error("ConsoleReaderThread interrupted");
        }
    }
}