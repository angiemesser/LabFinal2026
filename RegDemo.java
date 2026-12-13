import java.io.IOException;
import java.util.Arrays;
/**
 * Runs the vehicle registration workflow by reading CSV data, writing full,
 * overdue, and almost-due lists to an output file, and displaying the output path.
 *
 * @author Angie Messer
 * @version v.1
 * @since 12/9/2026
 */
public class RegDemo
{
    /**
     * Executes the registration tracking demonstration program.
     * 
     * @param args command-line arguments (not used)
     * @throws IOException if a file read or write error occurs
     */
    public static void main(String[] args)throws IOException{
        int size; //set to return of getArraySize()
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();
        size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners",ltState);
        CarOwner[] overDue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration",overDue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less",almostDue);
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());

    }
}