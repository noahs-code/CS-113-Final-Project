/* AssetQueueDriver - This method acts as the driver for the whole program, giving the user the ability to provide input through the console. This is done through the implementation of Scanner.
 *
 * List - This is imported to allow for the easy printing of a list to the console when called upon.
 * Scanner - This is imported to allow the user to provide input through the console
 *
 * @author Noah Shew
 * @version 1.0
 */

import java.util.List;
import java.util.Scanner;

public class AssetQueueDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); //Reads input from the console
        boolean isNotActive = false; //Status variable for the while loop

        AssetQueue newAssetQueue = new AssetQueue(); //Creates a new AssetQueue for the driver to use when active

        while (isNotActive != true) {

            System.out.println("What would you like to do?");
            System.out.println("1. Add a asset to the queue.");
            System.out.println("2. Remove a asset from the queue by name.");
            System.out.println("3. Retrieve the asset at the front of the queue.");
            System.out.println("4. Display queue size.");
            System.out.println("5. Display a sorted list of the assets.");
            System.out.println("6. Add a dependency between two assets.");
            System.out.println("7. See if an asset is retrievable depending on its dependencies.");
            System.out.println("8. Exit program.");
            System.out.println("Enter your choice: ");

            int choice = scanner.nextInt(); //Reads console for input of the next integer to then use as the choice

            switch (choice){
                case 1:
                    System.out.println("Enter the name of the asset: ");
                    String name = scanner.nextLine(); //buffer
                    name = scanner.nextLine();

                    System.out.println("Enter the quantity of the asset: ");
                    int quantity = scanner.nextInt();

                    Asset tempAsset = new Asset(name, quantity);

                    newAssetQueue.addAsset(tempAsset);

                    break;

                case 2:
                    System.out.println("Enter the name of the asset you want to remove: ");
                    String removeName = scanner.nextLine(); //buffer
                    removeName = scanner.nextLine();

                    newAssetQueue.removeAsset(removeName);

                    break;

                case 3:
                    newAssetQueue.retrieveAsset();

                    break;

                case 4:
                    int queueSize = newAssetQueue.getQueueSize();

                    System.out.println("Number of assets in the queue: " + queueSize);

                    break;

                case 5:
                    List<Asset> sortedAssets = newAssetQueue.getSortedAssets();

                    System.out.println("Sorted Assets: " + sortedAssets);

                    break;

                case 6:
                    System.out.println("Enter the name of the asset you want to give a dependency: ");
                    String assetName1 = scanner.nextLine(); //buffer
                    assetName1 = scanner.nextLine();

                    System.out.println("Enter the name of the asset you want to make the previous asset depend on: ");
                    String assetName2 = scanner.nextLine(); //buffer?


                    newAssetQueue.addDependency(assetName1,assetName2);

                    break;

                case 7:
                    System.out.println("Enter the name of the asset you want to check: ");
                    String assetCheckName = scanner.nextLine();
                    assetCheckName = scanner.nextLine();

                    boolean check = newAssetQueue.canRetrieveAsset(assetCheckName);

                    System.out.println("Can the asset be retrieved: " + check);

                    break;


                case 8:
                    System.out.println("Exiting program.");

                    isNotActive = true;

                    break;

                default:
                    System.out.println("Invalid choice, please enter a number 1 through 8."); //loops switch if invalid choice given
            }
        }
        scanner.close(); //Closes scanner when program finishes
    }
}
