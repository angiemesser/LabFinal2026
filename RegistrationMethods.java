import java.util.Scanner;
import java.io.*;
/**
 * Provides file input/output and registration filtering utilities for 
 * Looney Tunes vehicle registrations.
 * @author Angie Messer
 * @version v.1
 * @since 12/9/2026
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2026;
    /**
     * Prompts user for valid input CSV and output file and stores them. 
     */
    public void setFileNames(){
        Scanner keyboard = new Scanner(System.in);
        File file;
        System.out.print("Provide the location of the csv file to be processed (registration.csv): ");
        inputFileName = keyboard.nextLine();
        file = new File(inputFileName);
        while(!file.exists()){
            System.out.print("Incorrect location, provide the location of the csv file registration.csv): ");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }
        System.out.print("Provide a location for output (output.txt): ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * Counts and returns the number of data ros in the input CSV file, skipping the header row.
     * 
     * @return the number of car owner data rows in the file
     * @throws IOException if an error occurs while reading the input file
     */
    public int getArraySize() throws IOException{
        int counter = 0;
        String line;//capture lines from registration.csv
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        line = input.nextLine();
        while(input.hasNextLine()){
            line = input.nextLine();
            counter++;
        }
        input.close();
        return counter;
    }

    /**
     * Reads registration rows from the CSV file and populates the given CarOwner array.
     * 
     * @param inArray the CarOwner array to populate from the CSV file
     * @throws IOException if an error occurs while reading the input file
     */

    public void processTextToArray(CarOwner[ ] inArray) throws IOException{
        int index = 0;
        String line;//temp line from registration.csv
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        line = input.nextLine(); //consume header
        while(input.hasNextLine()){
            line = input.nextLine();
            String[] tokens = line.split(",");
            String last = tokens[0];
            String first = tokens[1];
            String license = tokens[2];
            int month = Integer.parseInt(tokens[3]);
            int year = Integer.parseInt(tokens[4]);
            inArray[index] = new CarOwner(first, last, license, month, year);
            index++;
        }
        input.close();
    }

    /**
     * Appends a section header and all CarOwner entries to the output file.
     * 
     * @param inMsg the header message printed before array contents
     * @param inArray the array of the CarOwner object to write to the file
     * @throws IOException if an error occurs while writing to the ouput file
     */
    public void printArrayToFile(String inMsg, CarOwner[ ] inArray) throws IOException {
        FileWriter file = new FileWriter(outputFileName,true);
        PrintWriter outputStream = new PrintWriter(file);
        outputStream.println(inMsg);
        for(CarOwner owner:inArray)
            outputStream.println(owner);

        outputStream.println();
        outputStream.close();
    }

    /**
     * Returns a new array of CarOwner objects whose registration are over 12 months old.
     * 
     * @param inArray the Array of all CarOwner records to check
     * @return an array of CarOwner objects with expired (over 12 months old) registration
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int totalMonths = REG_YEAR*12+REG_MONTH;
        int counter=0;
        int index=0;
        for(int i = 0;i<inArray.length;i++){
            if(totalMonths - inArray[i].getYear()*12+inArray[i].getMonth()>12)
                counter++;
        }

        CarOwner[] temp = new CarOwner[counter];
        for(int i = 0;i<inArray.length;i++){
            if(totalMonths - inArray[i].getYear()*12+inArray[i].getMonth()>12){
                temp[index] = inArray[i];
                index++;
            }
        }
        return temp;
    }

    /**
     * Returns a new array of CarOwner objects whose registrations are 10-12 months old
     * 
     * @param inArray the array of all CarOwner records to check
     * @return an array of CarOwner objects expiring within three months or less
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int totalMonths = REG_YEAR*12+REG_MONTH;
        int counter=0;
        int index=0;
        for(int i = 0;i<inArray.length;i++){
            if(totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())>=10 &&
            totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())<=12)
                counter++;
        }
        CarOwner[] temp = new CarOwner[counter];
        for(int i = 0;i<inArray.length;i++){
            if(totalMonths - inArray[i].getYear()*12+inArray[i].getMonth()>=10 &&
            totalMonths - (inArray[i].getYear()*12+inArray[i].getMonth())<=12){
                temp[index] = inArray[i];
                index++;
            }
        }
            return temp;
        
    }

    /**
     * This message returns the string path of the output file so that users know where to get the output file.
     * 
     * @return the ouput file path string
     */
    public String getOutputFileName(){
        return outputFileName;
    }
}//End RegistrationMethods class
