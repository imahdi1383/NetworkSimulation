import java.util.*;

public class NetworkNode {
    private String name;
    private String macAddress;
    private String ipAddress;
    private Map<String, String> arpCache;  // IP -> MAC
    private Map<String, NetworkNode> neighbors;  // name -> node

    public NetworkNode(String name, String macAddress, String ipAddress) {
        this.name = name;
        this.macAddress = macAddress;
        this.ipAddress = ipAddress;
        this.arpCache = new HashMap<>();
        this.neighbors = new HashMap<>();
    }

    public String getName() { return name; }
    public String getMacAddress() { return macAddress; }
    public String getIpAddress() { return ipAddress; }
    public Map<String, String> getArpCache() { return arpCache; }
    public Map<String, NetworkNode> getNeighbors() { return neighbors; }

    public void addNeighbor(NetworkNode neighbor) {
        neighbors.put(neighbor.getName(), neighbor);
    }

    public void addToArpCache(String ip, String mac) {
        arpCache.put(ip, mac);
    }

    @Override
    public String toString() {
        return name + " (IP: " + ipAddress + ", MAC: " + macAddress + ")";
    }
}
