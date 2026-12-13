
/**
 * Represents a citizen in the Country of Warner Brothers with a first and last name.
 *
 * @author Angie Messer
 * @version v.1
 * @since 12/9/2026
 */
public class Citizen
{
private String firstName;
private String lastName;
/**
 * Creates a Citizen with default names set to "No Name".
 */
public Citizen(){
    firstName = "No Name";
    lastName = "No Name";
}

/**
 * Creates a citizen with the specified first and last names
 * 
 * @param firstName the citizen's first name
 * @param lastName the citizen's last name 
 */

 public Citizen (String firstName, String lastName){
     this.firstName = firstName;
     this.lastName = lastName;
 }
 
 /**
  * Set the citizen's first name
  * 
  * @param firstName the new first name
  */
 public void setFirstName(String firstName){
     this.firstName=firstName;
    }
    /** Returns the citizen's first name.
     * 
     * @return the citizen's first name
     */
    public String getFirstName(){
        return firstName;
    }
    /**
  * Set the citizen's last name
  * 
  * @param lastName the new last name
  */
 public void setLastName(String lastName){
     this.lastName=lastName;
    }
    /** 
     * Returns the citizen's last name.
     * 
     * @return the citizen's last name
     * /
    public String getLastName(){
        return lastName;
    }
    
    /**
     * Returns the citizen's full name formatted as first name followed by last name
     * 
     * @return formatted full name string
     */
    public String toString(){
        return firstName + " " + lastName;
    }
 }//end citizen class