/* AssetQueue - This class holds the queue that holds the Asset objects for retrieval. It can add, remove, retrieve from the front, check size, reorder itself, and add dependencies between Assets.
 *
 * java.util.* - This class makes use of a lot of methods like List, Set, Map, Queue, PriorityQueue, TreeSet, and ArrayList, so this imports a lot of java libraries for usage.
 *
 * @author Noah Shew
 * @version 1.0
 */

import java.util.*;

public class AssetQueue {
    //Variables
    public Queue<Asset> assetQueue;
    public Set<String> assetNames;
    public Map<String, Asset> assetMap;
    public PriorityQueue<Asset> priorityQueue;
    public TreeSet<Asset> assetTreeSet;
    public List<Asset> sortedAssetList;

    public boolean[][] dependencyMatrix; //boolean to indicate dependencies. returns true if something must be retrieved before something else

    public Map<String, Integer> assetIndexes;
    public int addIndex = 0;

    /* AssetQueue - This is the constructor for the Asset Queue class. it initializes all of the variables needed for the class to complete the methods below. They store data that is helpful in operating each of the methods when called upon.
     *
     */
    public AssetQueue(){ //initializes all the variables found above
        assetQueue = new LinkedList<>();
        assetNames = new HashSet<>();
        assetMap = new HashMap<>();
        priorityQueue = new PriorityQueue<>(Comparator.comparingInt(Asset::getQuantity)); //asset implements comparable. Takes the assets and sorts them by quantities. Explained in example video
        assetTreeSet = new TreeSet<>();
        sortedAssetList = new ArrayList<>(); //Arraylist instead of linkedlist because it expands automatically
        dependencyMatrix = new boolean[50][50];
        assetIndexes = new HashMap<>();
    }

    /* addAsset - This method adds an Asset object to the AssetQueue queue. Uses .offer() to add assets to the Queue, and then prints to the console to signify that it has added an Asset to the Queue. Has error checking to make sure that the asset being added is valid.
     *
     * @param asset - this parameter is the asset that is provided and will be used to add to the Queue.
     */
    public void addAsset(Asset asset){ //adds an asset to the queue
        String assetName = asset.getName();

        if (asset == null){
            System.out.println("Asset could not be added due to it being null.");
            return; //exits the method before it can be added
        }

        if (assetQueue.offer(asset)){
            System.out.println("Asset added: \n" + asset);

            assetNames.add(assetName); //adds the assetName to the linkedlist

            assetMap.put(assetName, asset); //key is 'assetName', value is the quantity stored in 'asset'.

            priorityQueue.offer(asset);

            assetTreeSet.add(asset);

            sortedAssetList.add(asset);
            sortedAssetList.sort(Comparator.comparing(Asset::getName)); //Similarly to the priorityQueue above, takes assets in the sortedAssetList ArrayList and sorts them by names. uses the getName method in the asset class to retrieve names for comparison

            assetIndexes.put(asset.getName(), addIndex); //assigns the index
            addIndex++;
        } else {
            System.out.println("Asset could not be added.");
        }
    }

    /* removeAsset - This method, as the name implies, removes the specified Asset by using the name provided to search for it in the Queue, and then remove it using the .remove() method. It removes the object from the Queue and then prints to the console to signify what was removed.
     *
     * @param name - This parameter is the name provided to the method that the method will use to find the Asset object that needs to be removed.
     */
    public void removeAsset(String name){ //removes an asset from the queue by searching for it by name
        Asset tempAsset = assetMap.get(name); //returns the value associated with the name. the name is the key being searched for

        if (tempAsset == null || assetQueue.isEmpty()){
            System.out.println("Asset could not be found or removed.");
            return; //ends the method before it can remove an asset
        }
        //Else:
        assetQueue.remove(tempAsset);

        System.out.println("Asset removed from queue: \n" + tempAsset);

        assetNames.remove(name);

        assetMap.remove(name);

        priorityQueue.remove(tempAsset);

        assetTreeSet.remove(tempAsset);

        sortedAssetList.remove(tempAsset);

        assetIndexes.remove(name);
    }

    /* retrieveAsset - This method uses .poll() to access the Asset object at the front of the Queue and then to remove it. Once removed and retrieved from the list, it prints to the console to signify that it has retrieved the Asset at the beginning of the Queue, returning it.
     *
     * @return tempAsset - Returns the asset that was removed from the front of the Queue.
     */
    public Asset retrieveAsset(){ //retrieves the asset at the front of the queue and removes it from queue
        Asset tempAsset = assetQueue.poll(); //removes the asset when polled
        String assetName = tempAsset.getName();

        System.out.println("Asset retrieved: \n" + tempAsset);

        assetNames.remove(assetName); //same as the remove function, because it is still being removed.

        assetMap.remove(assetName); //same as the remove function, because it is still being removed.

        priorityQueue.remove(tempAsset); //same as the remove function, because it is still being removed.

        assetTreeSet.remove(tempAsset); //same as the remove function, because it is still being removed.

        sortedAssetList.remove(tempAsset); //same as the remove function, because it is still being removed.

        assetIndexes.remove(assetName); //same as the remove function, because it is still being removed.

        return tempAsset;
    }

    /* getQueueSize - This method returns the size of the Queue using .size().
     *
     * @return - if the Queue has objects in it, it will measure the size of the Queue and return it
     * @return - if the Queue is empty, it will return a zero.
     */
    public int getQueueSize(){ //returns the current size of the queue
        if (!assetQueue.isEmpty()){ //if assetQueue is NOT empty, return size
            return assetQueue.size();
        } else {//if the queue is empty, return 0
            return 0;
        }
    }

    /* getQueue - This method makes a copy of the existing assetQueue LinkedList and then returns it.
     *
     * @return - Returns a new copy of the current assetQueue Linked List.
     */
    public Queue<Asset> getQueue(){ //returns a copy of the queue
        return new LinkedList<>(assetQueue); //Makes copy, copies the assetqueue list to it, and returns it. Improved from midterm to not just return the exact queue.
    }

    /* getAssetNames - This method makes a copy HashSet and copies all of the asset names from assetNames to it, and then returns it.
     *
     * @return - Returns a new HashSet of the current assetNames HashSet.
     */
    public Set<String> getAssetNames(){ //returns a Set of the asset names that are in the queue
        return new HashSet<>(assetNames);
    }

    /* getAssetMap - This method returns a copy HashMap of the current assetMap when called on.
     *
     * @return - Creates a new HashMap and copies the current assetMap HashMap to it, before returning it.
     */
    public Map<String, Asset> getAssetMap(){ //returns a Map of the asset names and their assets that are in the queue
        return new HashMap<>(assetMap); //returns a copy of the assetMap by making a new hashmap and copying the original to it
    }

    /* getPriorityQueue - This method returns a copy PriorityQueue of the current priorityQueue when called on. When called on it returns the organized priority queue, which might be different from the entry order of Assets.
     *
     * @return - Creates a new PriorityQueue, copying the current priorityQueue to itself and returning it.
     */
    public PriorityQueue<Asset> getPriorityQueue(){ //returns a priority queue of assets based on their quantities
        return new PriorityQueue<>(priorityQueue); //returns a copy of the priorityQueue by making new PriorityQueue and copying the original to it
    }

    /* getAssetTree - This method makes a copy TreeSet and copies the original stored in the AssetQueue to it.
     *
     * @return - Returns a copy of the assetTreeSet TreeSet stored in the current AssetQueue, returning the copy.
     */
    public TreeSet<Asset> getAssetTree(){ //returns a Set of assets sorted by their names
        return new TreeSet<>(assetTreeSet); //returns a new TreeSet that had the original TreeSet copied to it
    }

    /* getSortedAssets - This method returns a copy ArrayList of a sorted version of the Assets.
     *
     * @return - Returns a new copy of the ArrayList, taken from the sortedAssetList that is in the AssetQueue at time of call.
     */
    public List<Asset> getSortedAssets(){ //returns a List of assets sorted by name
        return new ArrayList<>(sortedAssetList); //returns a new ArrayList that has the original ArrayList copied to it.
    }

    /* addDependency - This method uses the two provided asset name parameters to search for the assets and then assign them to the dependency matrix, giving them a dependency. When it has successfully applied the dependency, it will
     *
     * @param assetName1 - This String is the name of the asset that the dependency is being applied to. When applied, this asset must be retrieved second, after asset 2.
     * @param assetName2 - This String is the name of the asset that the dependency is supposed to be tied to. It will need to be accessed and retrieved first before asset 1.
     */
    public void addDependency(String assetName1, String assetName2){ //adds a dependency which indicates that assetName2 must be retrieved before assetName1
        Integer i = assetIndexes.get(assetName1); //Returns an Integer, not an int
        Integer j = assetIndexes.get(assetName2); //Returns an Integer, not an int

        if ((i != null) && (j != null)){ //if both i and j exist, then the dependency matrix of them is true, meaning that asset 2 must be retrieved before asset 1
            dependencyMatrix[i][j] = true;
        }

        System.out.printf("%s must be retrieved before %s%n", assetName2, assetName1);
    }

    /* canRetrieveAsset - This method is used to check if there is a dependency that has been applied to a specific Asset. It searches for the asset to check with the provided parameter.
     *
     * @param assetName - This is the name of the asset that is being searched for to check if it has any dependencies.
     * @return - checks to see if the indexes match those within the dependency matrix, and if so, it will return true or false depending on if the asset has a dependency that needs to be fulfilled before being retrieved.
     */
    public boolean canRetrieveAsset(String assetName) { //checks to see if an asset can be retrieved by checking its dependencies
        Integer tempIndex = assetIndexes.get(assetName);

        if (tempIndex != null) {

            for (int i = 0; i < dependencyMatrix.length; i++) {
                if (dependencyMatrix[tempIndex][i]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

}
