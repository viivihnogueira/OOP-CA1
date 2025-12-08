/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExercisePackage;

import java.util.ArrayList;

/**
 *
 * @author matheus
 */
public class AllExercises {

    private ArrayList<Exercise> allExercisesList;

    /// constructor
    public AllExercises() {
        allExercisesList = new ArrayList<>();       /// instantiate list
        initializeExercises();
    }

    private void initializeExercises() {
        /// creating exercises and adding them to the allExercises
        
        ///(String name, String muscleGroup, String goal, int duration, int caloriesBurned)
        
        allExercisesList.add(new Exercise("Jumping Jacks", "Upper Body", "Lose Weight", 10, 50));
        allExercisesList.add(new Exercise("Push-ups", "Upper Body", "Lose Weight", 12, 55));
        allExercisesList.add(new Exercise("Mountain Climbers", "Upper Body", "Lose Weight", 10, 60));
        allExercisesList.add(new Exercise("Burpees", "Upper Body", "Lose Weight", 8, 65));
        allExercisesList.add(new Exercise("Shadow Boxing", "Upper Body", "Lose Weight", 10, 45));

        // Lose Weight - Lower Body
        allExercisesList.add(new Exercise("Squats", "Lower Body", "Lose Weight", 12, 60));
        allExercisesList.add(new Exercise("Lunges", "Lower Body", "Lose Weight", 10, 55));
        allExercisesList.add(new Exercise("Jump Squats", "Lower Body", "Lose Weight", 10, 65));
        allExercisesList.add(new Exercise("Step-ups", "Lower Body", "Lose Weight", 10, 50));
        allExercisesList.add(new Exercise("High Knees", "Lower Body", "Lose Weight", 8, 45));

        // Build Muscle - Upper Body
        allExercisesList.add(new Exercise("Bench Press", "Upper Body", "Build Muscle", 10, 50));
        allExercisesList.add(new Exercise("Pull-ups", "Upper Body", "Build Muscle", 8, 60));
        allExercisesList.add(new Exercise("Bicep Curls", "Upper Body", "Build Muscle", 10, 40));
        allExercisesList.add(new Exercise("Tricep Dips", "Upper Body", "Build Muscle", 10, 45));
        allExercisesList.add(new Exercise("Shoulder Press", "Upper Body", "Build Muscle", 10, 50));

        // Build Muscle - Lower Body
        allExercisesList.add(new Exercise("Deadlifts", "Lower Body", "Build Muscle", 10, 65));
        allExercisesList.add(new Exercise("Leg Press", "Lower Body", "Build Muscle", 12, 70));
        allExercisesList.add(new Exercise("Calf Raises", "Lower Body", "Build Muscle", 10, 35));
        allExercisesList.add(new Exercise("Hamstring Curls", "Lower Body", "Build Muscle", 10, 40));
        allExercisesList.add(new Exercise("Glute Bridges", "Lower Body", "Build Muscle", 10, 45));
    }

    /// return the list
    public ArrayList<Exercise> getAllExercises() {
        return allExercisesList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ExerciseList -\n");
        for (Exercise e : allExercisesList) {
            sb.append("  ").append(e.toString()).append("\n");
        }
        return sb.toString();
    }
}
