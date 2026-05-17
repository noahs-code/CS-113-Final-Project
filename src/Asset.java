/* Asset.java - This class is the class that is the template for the Asset objects being stored in the AssetQueue queue.
 *
 * @author Noah Shew
 * @version 1.0
 */

public class Asset implements Comparable<Asset>{ //implements comparable to allow for sorting by name
    //Default variables
    String DEFAULT_NAME = "DEFAULT_ASSET";
    int DEFAULT_QUANTITY = 5; //may need to make 0

    //Instance variables
    String name;
    int quantity;

    //Default constructor
    /* Asset - This is the default constructor for the Asset class, if it is called upon with no parameters.
     *
     */
    public Asset(){
        this.name = DEFAULT_NAME;
        this.quantity = DEFAULT_QUANTITY;
    }

    //Full constructor
    /* Asset - The full constructor which assigns values to the name and quantity when called upon with parameters.
     *
     * @param name - The name of the Asset, stored in it as a String variable.
     * @param quantity - The quantity of the Asset, stored in it as an int variable.
     */
    public Asset(String name, int quantity){
        setAll(name, quantity);
    }

    //Copy constructor
    /* Asset - This is the copy constructor for if there is ever a need to copy the Asset object.
     *
     * @param other - The other Asset object that the new one will be copying from.
     */
    public Asset(Asset other){
        this.name = other.name;
        this.quantity = other.quantity;
    }

    //Setters
    /* setAll - This method uses the other setter methods to provide a concise way of setting the name and quantity of an Asset object.
     *
     * @param name - The name of the Asset, stored in it as a String variable.
     * @param quantity - The quantity of the Asset, stored in it as an int variable.
     */
    public void setAll(String name, int quantity){
        this.setName(name);
        this.setQuantity(quantity);
    }

    /* setName - This method sets the name variable contained within the Asset object. Has error checking to make sure the parameter provided is valid.
     *
     * @param name - The name of the Asset, stored in it as a String variable.
     */
    public void setName(String name){
        if (name != null){
            this.name = name;
        } else {
            System.out.println("Could not set asset name.");
        }
    }

    /* setQuantity - This method sets the quantity variable contained within the Asset object. Has error checking to make sure the parameter provided is valid.
     *
     * @param quantity - The quantity of the Asset, stored in it as an int variable.
     */
    public void setQuantity(int quantity){
        if(quantity > 0) { //if quantity is greater than zero, prevents negatives
            this.quantity = quantity;
        } else {
            System.out.println("Could not set asset quantity.");
        }
    }

    //Getters
    /* getName - This method returns the name of the Asset object being called upon, when called.
     *
     * @return - returns the name variable currently in the Asset object.
     */
    public String getName(){
        return this.name;
    }

    /* getQuantity - This method returns the quantity of the Asset object being called upon, when called.
     *
     * @return - returns the quantity variable currently in the Asset object.
     */
    public int getQuantity(){
        return this.quantity;
    }

    //To-String, equals, and other methods
    /* toString - This method converts the name and quantity variables into a string format for easier printing to the console.
     *
     * @return - returns a formatted string including both the name and quantity variables.
     */
    @Override
    public String toString (){
        return String.format("Name of Asset: %s%nQuantity of Asset: %d", name, quantity); //formats it automatically into two lines of text for easier printing
    }

    /* equals - Compares the variables of two objects, and helps with the search to remove Asset objects from things like the AssetQueue
     *
     * @param object - This is the object that is being provided to the equals method for comparison against the Asset object it was called with.
     * @return - returns a boolean to either say that the two objects are equal to eachother / the same by true, or that the two objects are different from eachother by false
     */
    @Override
    public boolean equals(Object object){ //Much more comprehensive equals method, fixed from the Midterm feedback
        if (this == object){ //if the asset object being compared with the object object are the exact same thing, return true
            return true;
        }

        if (object == null || getClass() != object.getClass()){ //if the object being compared to doesn't exist, OR is of a type of class that isn't the same as asset, return false. allows to safely cast to Asset below
            return false;
        }

        Asset other = (Asset) object; //Classifies, or casts, the 'object' as an Asset object, making it the 'other' object that the Asset object this method is being used on is comparing itself to
        return name.equals(other.name) && quantity ==  other.quantity; //returns if the names and quantities of the objects are equal to eachother
    }

    /* compareTo - this method uses the implementation of Comparable to compare two Asset objects using the name variables from each
     *
     * @param asset - This is the Asset object that is being compared with the object used to call this method.
     * @return - returns either true or false depending on if the two objects are the same or not. Is an int so it can be used for organization and ordering in AssetQueue.
     */
    @Override
    public int compareTo (Asset asset){ //implemented from comparable
        return this.name.compareTo(asset.name); //compares the name of the original object to the asset object being called in the compareTo method
    }
}
