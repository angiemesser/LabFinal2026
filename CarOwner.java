
/**
 * Represents a car owner who extends Citizen and tracks a license number 
 * and registration expiration month and year..
 *
 * @author Angie Messer
 * @version v.1
 * @since 12/9/2026
 */
public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;

    /**
     * Creates a CarOwner with default name values and unassigned registration fields
     */
    public CarOwner(){
        super();
        license = "Not Assigned";
        month = 0;
        year = 0; 
    }

    /**
     * Create a CarOwner with a given name, license, and registration expiration date
     * 
     * @param firstName the owner's first name
     * @param lastName the owner's last name
     * @param license the owner's license number
     * @param month the registration expiration month
     * @param year the registration expiration year
     */
    public CarOwner(String firstName, String lastName, String license, int month, int year){
        super(firstName, lastName);
        this.license=license;
        this.month=month;
        this.year=year;
    }

    /**
     * Set the owner's license number
     * 
     * @param license the new license number
     */
    public void setLicense(String license){
        this.license=license;
    }

    /**
     * Returns the owner's license number
     * 
     * @return license the owner'slicense number
     */
    public String getLicense(){
        return license;
    }

    /**
     * Sets the registration expiration month
     * 
     * @param month the registration month (1-12)
     */
    public void setMonth(int month){
        this.month=month;
    }

    /** Returns the registration expiration month
     * 
     * @return the registration month
     */
    public int getMonth(){
        return month;
        /**
         * Returns the registration expiration year
         * 
         * @param year the registration year
         */
    }

    public void setYear(int year){
        this.year=year;
    }

    /**
     *  Returns the registration expiration year
     * 
     * @return the registration year
     */
    public int getYear(){
        return year;
    }

    /**
     * Returns a formatted string containing the owner's name, license, and expiration date
     * 
     * @return formatted string representation of the CarOwner
     */
    public String toString(){
        String output = super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
        return output;
    }
}