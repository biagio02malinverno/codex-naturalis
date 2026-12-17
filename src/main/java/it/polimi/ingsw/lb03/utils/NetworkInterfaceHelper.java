package it.polimi.ingsw.lb03.utils;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.List;

public final class NetworkInterfaceHelper {
    /**
     * @return a list of local IP addresses based on the available network interfaces
     * @throws SocketException if an I/O error occurs
     */
    public static List<String> getLocalIpAddresses() throws SocketException {
        return Collections.list(NetworkInterface.getNetworkInterfaces()).stream()
                .flatMap(networkInterface -> Collections.list(networkInterface.getInetAddresses()).stream())
                .filter(inetAddress -> !inetAddress.isLoopbackAddress() && inetAddress.isSiteLocalAddress())
                .map(InetAddress::getHostAddress)
                .toList();
    }
}