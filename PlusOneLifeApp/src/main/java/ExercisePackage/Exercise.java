/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExercisePackage;

/**
 *
 * @author matheus
 */
public class Exercise {

    private String name;
    private String muscleGroup;     /// "upper body" or "lower body"
    private String goal;            /// "lose weight" or "build muscle"
    private int duration;           /// min
    private int caloriesBurned;     /// kcal

    public Exercise(String inName, String inMuscleGroup, String inGoal, int inDuration, int inCaloriesBurned) {
        this.name = inName;
        this.muscleGroup = inMuscleGroup;
        this.goal = inGoal;
        this.duration = inDuration;
        this.caloriesBurned = inCaloriesBurned;
    }

    public String getName() {
        return name;
    }

    public String getMuscleGroup() {
        return muscleGroup;
    }

    public String getGoal() {
        return goal;
    }

    public int getDuration() {
        return duration;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    @Override
    public String toString() {
        return "Exercise :\n"
                + "   name = " + name + "\n"
                + "   muscleGroup = " + muscleGroup + "\n"
                + "   goal = " + goal + "\n"
                + "   duration = " + duration + " min\n"
                + "   caloriesBurned = " + caloriesBurned + " kcal\n";
    }
}
