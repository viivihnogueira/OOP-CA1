/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExercisePackage;

/**
 *
 * @author matheus
 */
public class DoneExercise {

    private String name;
    private String muscleGroup;
    private int duration;
    private String intensity;
    private String date;
    private int caloriesBurned;

    /// Constructor
    public DoneExercise(String inName, String inMuscleGroup, int inDuration, String inIntensity, String inDate, int inCaloriesBurned) {
        this.name = inName;
        this.muscleGroup = inMuscleGroup;
        this.duration = inDuration;
        this.intensity = inIntensity;
        this.date = inDate;
        this.caloriesBurned = inCaloriesBurned;
    }

    public String getName() {
        return name;
    }

    public String getMuscleGroup() {
        return muscleGroup;
    }

    public int getDuration() {
        return duration;
    }

    public String getIntensity() {
        return intensity;
    }

    public String getDate() {
        return date;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    @Override
    public String toString() {
        return "Exercise Done {\n"
                + "   name = " + name + "\n"
                + "   muscleGroup = " + muscleGroup + "\n"
                + "   duration = " + duration + " min\n"
                + "   intensity = " + intensity + "\n"
                + "   date = " + date + "\n"
                + "   caloriesBurned = " + caloriesBurned + " kcal\n"
                + "}";
    }
}
