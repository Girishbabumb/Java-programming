import java.util.Scanner;

public class inheritancesss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Get IP and CIDR input
        System.out.print("Enter IP address (e.g., 192.168.1.0): ");
        String ip = sc.nextLine();
        System.out.print("Enter CIDR (e.g., 26): ");
        int cidr = sc.nextInt();
        sc.close();

        // Step 2: Calculate subnet mask
        int mask = 0xFFFFFFFF << (32 - cidr);
        String subnetMask = toIp(mask);

        // Step 3: Calculate number of hosts
        int hostBits = 32 - cidr;
        int totalHosts = (int) Math.pow(2, hostBits) - 2;

        // Step 4: Find first and last host
        int ipValue = toInt(ip);
        int network = ipValue & mask;
        int firstHost = network + 1;
        int lastHost = network + totalHosts;

        // Step 5: Display results
        System.out.println("\n--- Subnet Details ---");
        System.out.println("Subnet Mask: " + subnetMask);
        System.out.println("Usable Hosts: " + totalHosts);
        System.out.println("First Host: " + toIp(firstHost));
        System.out.println("Last Host: " + toIp(lastHost));
    }

    // Convert dotted IP (e.g., 192.168.1.0) → number
    static int toInt(String ip) {
        String[] parts = ip.split("\\.");
        int value = 0;
        for (String p : parts) value = (value << 8) + Integer.parseInt(p);
        return value;
    }

    // Convert number → dotted IP format
    static String toIp(int num) {
        return ((num >> 24) & 255) + "." +
               ((num >> 16) & 255) + "." +
               ((num >> 8) & 255) + "." +
               (num & 255);
    }
}