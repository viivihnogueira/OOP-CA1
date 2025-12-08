/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExercisePackage;

import SharedPackage.User;
import javax.swing.JOptionPane;
import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author matheus
 */
public class DoneExerciseFileManager {

    private final String FILE_NAME = "exercise_done_records.txt";       /// File Name
    
    /// Save ALL exercise in the arrayList to the file
    public void saveAllExercises(AllDoneExercise allDone) {
        try (BufferedWriter bwr = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (DoneExercise e : allDone.getDoneList()) {
                /// save FORMAT: name;muscleGroup;duration;intensity;date;calories      (String)
                bwr.write(e.getName() + ";"
                        + e.getMuscleGroup() + ";"
                        + e.getDuration() + ";"
                        + e.getIntensity() + ";"
                        + e.getDate() + ";"
                        + e.getCaloriesBurned());
                bwr.newLine();
            }
            /// Msg > Success
            /*
            JOptionPane.showMessageDialog(null, "All exercises saved successfully to the file.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            */
        } catch (IOException ex) {
            /// Msg > Error
            JOptionPane.showMessageDialog(null, "Error saving exercises to the file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /// read ALL exercises from the file and return an arraylist of DoneExercise
    public AllDoneExercise loadAllExercises() {
        AllDoneExercise allDone = new AllDoneExercise();

        try (BufferedReader brd = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = brd.readLine()) != null) {
                String[] parts = line.split(";");                   /// Break down the string into parts (6)
                if (parts.length == 6) {
                    DoneExercise e = new DoneExercise(              /// Create a new DoneExercise from data retrieved
                            parts[0],                               /// name
                            parts[1],                               /// muscleGroup
                            Integer.parseInt(parts[2]),             /// duration
                            parts[3],                               /// intensity
                            parts[4],                               /// date
                            Integer.parseInt(parts[5])              /// calories
                    );
                    allDone.addExerciseDone(e);                     /// pass objt to the list
                }
            }
            JOptionPane.showMessageDialog(null, "All exercises loaded successfully.",               /// Msg > Success
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error loading exercises: " + ex.getMessage(),      /// Msg > Error
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        return allDone;
    }   
} /// End Class
