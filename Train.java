package models;

/**
 * SE2 Project - Group Work
 * This class handles basic Train configurations for our reservation system.
 */
public class Train {
    // We customized the field names for our current project setup
    private int trainId;          
    private String nameOfTrain;    
    private int maxSeats;          

    public Train(int trainId, String nameOfTrain, int maxSeats) {
        this.trainId = trainId;
        this.nameOfTrain = nameOfTrain;
        this.maxSeats = maxSeats;
    }

    // Standard Getters for system interaction
    public int getTrainId()       { return trainId; }
    public String getNameOfTrain() { return nameOfTrain; }
    public int getMaxSeats()      { return maxSeats; }

    // Standard Setters to update train profiles
    public void setTrainId(int trainId)             { this.trainId = trainId; }
    public void setNameOfTrain(String nameOfTrain)   { this.nameOfTrain = nameOfTrain; }
    public void setMaxSeats(int maxSeats)           { this.maxSeats = maxSeats; }

    @Override
    public String toString() {
        return "Train ID: " + trainId + " | Name: " + nameOfTrain + " | Max Capacity: " + maxSeats;
    }
}