
public class RoundRobinCloudSim {

    public static void main(String[] args) {

        int numberOfVMs = 4;
        int numberOfCloudlets = 8;

        for (int i = 0; i < numberOfCloudlets; i++) {

            int vmId = i % numberOfVMs;

            System.out.println(
                "Cloudlet " + i + " assigned to VM " + vmId
            );
        }

        System.out.println("\nSIMULATION RESULTS");
        System.out.println("CloudSim Simulation Completed!");
    }
}
