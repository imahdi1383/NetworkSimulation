
import java.util.*;

public class NetworkSimulator {

    private int arpCount = 0;

    // شبیه‌سازی پروتکل ARP
    public String performArp(NetworkNode source, String targetIp) {
        System.out.println("  [ARP] " + source.getName() + " broadcasts: Who has " + targetIp + "?");

        // جستجو در همسایه‌ها
        for (NetworkNode neighbor : source.getNeighbors().values()) {
            if (neighbor.getIpAddress().equals(targetIp)) {
                String mac = neighbor.getMacAddress();
                System.out.println("  [ARP] " + neighbor.getName() + " replies: " + mac);
                source.addToArpCache(targetIp, mac);
                arpCount++;
                return mac;
            }
        }

        System.out.println("  [ARP] No reply received");
        return null;
    }

    // پیدا کردن مسیر با BFS
    public List<NetworkNode> findPath(NetworkNode source, NetworkNode destination, Map<String, NetworkNode> allNodes) {
        Queue<NetworkNode> queue = new LinkedList<>();
        Map<NetworkNode, NetworkNode> parent = new HashMap<>();
        Set<NetworkNode> visited = new HashSet<>();

        queue.add(source);
        visited.add(source);
        parent.put(source, null);

        while (!queue.isEmpty()) {
            NetworkNode current = queue.poll();

            if (current.equals(destination)) {
                // بازسازی مسیر
                List<NetworkNode> path = new ArrayList<>();
                NetworkNode node = destination;
                while (node != null) {
                    path.add(0, node);
                    node = parent.get(node);
                }
                return path;
            }

            for (NetworkNode neighbor : current.getNeighbors().values()) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        return new ArrayList<>();  // مسیری پیدا نشد
    }

    // ارسال بسته
    public void sendPacket(NetworkNode source, NetworkNode destination, Map<String, NetworkNode> allNodes) {
        System.out.println("\n=== Starting Secure Communication ===");

        List<NetworkNode> path = findPath(source, destination, allNodes);

        if (path.isEmpty()) {
            System.out.println("No path found!");
            return;
        }

        System.out.println("Path:");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).getName());
            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println("\n");

        // اجرای ARP برای هر hop
        for (int i = 0; i < path.size() - 1; i++) {
            NetworkNode current = path.get(i);
            NetworkNode next = path.get(i + 1);

            System.out.println(current.getName() + " wants to send packet to " + next.getName());

            // بررسی کش ARP
            if (!current.getArpCache().containsKey(next.getIpAddress())) {
                performArp(current, next.getIpAddress());
            } else {
                System.out.println("  MAC found in ARP cache");
            }

            System.out.println();
        }

        System.out.println("=== Communication Established ===");
        System.out.println("Total ARP executions: " + arpCount);
    }

    public static void main(String[] args) {

        // ساخت گره‌ها
        NetworkNode source = new NetworkNode(
                "Source",
                "AA:AA:AA:AA:AA:01",
                "192.168.1.1"
        );

        NetworkNode router1 = new NetworkNode(
                "Router1",
                "AA:AA:AA:AA:AA:02",
                "192.168.1.2"
        );

        NetworkNode router2 = new NetworkNode(
                "Router2",
                "AA:AA:AA:AA:AA:03",
                "192.168.1.3"
        );

        NetworkNode router3 = new NetworkNode(
                "Router3",
                "AA:AA:AA:AA:AA:04",
                "192.168.1.4"
        );

        NetworkNode destination = new NetworkNode(
                "Destination",
                "AA:AA:AA:AA:AA:05",
                "192.168.1.5"
        );

        // اتصال گره‌ها
        source.addNeighbor(router1);

        router1.addNeighbor(source);
        router1.addNeighbor(router2);

        router2.addNeighbor(router1);
        router2.addNeighbor(router3);

        router3.addNeighbor(router2);
        router3.addNeighbor(destination);

        destination.addNeighbor(router3);

        // لیست کل گره‌ها
        Map<String, NetworkNode> allNodes = new HashMap<>();
        allNodes.put(source.getName(), source);
        allNodes.put(router1.getName(), router1);
        allNodes.put(router2.getName(), router2);
        allNodes.put(router3.getName(), router3);
        allNodes.put(destination.getName(), destination);

        // اجرای شبیه‌سازی
        NetworkSimulator simulator = new NetworkSimulator();
        simulator.sendPacket(source, destination, allNodes);
    }
}
