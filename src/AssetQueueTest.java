/* AssetQueueTest - This class acts as the JUnit test class for the AssetQueue class. It has multiple test cases, all making sure to test the correctness of all of the methods in the AssetQueue class.
 *
 * @author Noah Shew
 * @version 1.0
 */

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class AssetQueueTest {

    @Test
    void testAddAsset() {
        AssetQueue assetQueue = new AssetQueue(); //Used in all tests, it is a call to set up a new assetQueue with the constructor
        Asset asset = new Asset("Asset 1", 10);
        assetQueue.addAsset(asset);

        assertFalse(assetQueue.getQueue().isEmpty(), "Queue is empty.");
    }

    @Test
    void testRemoveAsset() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        assetQueue.addAsset(asset);

        assetQueue.removeAsset("Asset 1");
        assertTrue(assetQueue.getQueue().isEmpty(), "Queue is not empty.");
    }

    @Test
    void testRetrieveAsset() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        Asset asset2 = new Asset("Asset 2", 5);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset2);

        assertEquals(asset, assetQueue.retrieveAsset());
        assertEquals(1, assetQueue.getQueue().size());
    }

    @Test
    void testGetQueueSize() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        assetQueue.addAsset(asset);

        assertEquals(1, assetQueue.getQueue().size());

        Asset asset2 = new Asset("Asset 2", 5);
        assetQueue.addAsset(asset2);

        assertEquals(2, assetQueue.getQueue().size());

        Asset asset3 = new Asset("Asset 3", 15);
        assetQueue.addAsset(asset3);

        assertEquals(3, assetQueue.getQueue().size());
    }

    @Test
    void testGetQueue() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        Asset asset2 = new Asset("Asset 2", 5);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset2);

        assertEquals(asset, assetQueue.getQueue().poll());
        assetQueue.retrieveAsset();
        assertEquals(asset2, assetQueue.getQueue().poll());
    }

    @Test
    void testGetAssetNames() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        Asset asset2 = new Asset("Asset 2", 5);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset2);

        assertTrue(assetQueue.getAssetNames().contains("Asset 1")); //had to look up and refer to the notes for ".contains()"
        assertTrue(assetQueue.getAssetNames().contains("Asset 2"));
        assertFalse(assetQueue.getAssetNames().contains("Asset 3"));
    }

    @Test
    void testGetAssetMap() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        Asset asset2 = new Asset("Asset 2", 5);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset2);

        assertEquals(asset, assetQueue.getAssetMap().get("Asset 1"));
        assertEquals(asset2, assetQueue.getAssetMap().get("Asset 2"));
    }

    @Test
    void testPriorityQueue() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        Asset asset2 = new Asset("Asset 2", 5);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset2);

        assertEquals(asset2, assetQueue.getPriorityQueue().poll());
    }

    @Test
    void testGetAssetTree() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("B", 10);
        Asset asset2 = new Asset("C", 5);
        Asset asset3 = new Asset("A", 15);
        assetQueue.addAsset(asset2);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset3);

        assertEquals(asset3, assetQueue.getAssetTree().pollFirst()); //asset3 should have the 'first' alphabetical name. When polling the list, it should show asset 3 first
    }

    @Test
    void testGetSortedAssets() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("B", 10);
        Asset asset2 = new Asset("C", 5);
        Asset asset3 = new Asset("A", 15);
        assetQueue.addAsset(asset2);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset3);

        List<Asset> newList = assetQueue.getSortedAssets();

        assertEquals(asset3, newList.get(0)); //asset3 should be in position 1
        assertEquals(asset, newList.get(1)); //asset should be in position 2
        assertEquals(asset2, newList.get(2)); //asset2 should be in the last position/index
    }

    @Test
    void testAddDependency() {
        AssetQueue assetQueue = new AssetQueue();
        Asset asset = new Asset("Asset 1", 10);
        Asset asset2 = new Asset("Asset 2", 5);
        assetQueue.addAsset(asset);
        assetQueue.addAsset(asset2);

        assetQueue.addDependency("Asset 1", "Asset 2");

        assertTrue(assetQueue.canRetrieveAsset("Asset 2")); //can retrieve asset2 first. also checks to see that the canRetrieveAsset method works
        assertFalse(assetQueue.canRetrieveAsset("Asset 1")); //cannot retrieve asset1 before it retrieves asset2
    }
}