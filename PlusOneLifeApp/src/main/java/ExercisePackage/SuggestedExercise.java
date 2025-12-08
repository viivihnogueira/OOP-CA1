/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExercisePackage;

import SharedPackage.User;
import java.util.ArrayList;

public class SuggestedExercise {

    private User user;
    private ArrayList<Exercise> suggestedList;

    /// suggested exerc list

    /// constructor
    public SuggestedExercise(User user) {
        this.user = user;
        this.suggestedList = new ArrayList<>();
    }

    /// Filter exercises based on user data (lose weight/build muscle)
    public void createSuggestedList(ArrayList<Exercise> inAllExercisesList) {
        for (Exercise e : inAllExercisesList) {

            /// Lose weight or build muscle exercise attributes matches w/ user data goal
            if (user.getFitnessGoal().equalsIgnoreCase(e.getGoal())) {
                suggestedList.add(e);
            }
        }
    }

    // return suggeted list
    public ArrayList<Exercise> getSuggestedList() {
        return suggestedList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        
        sb.append("=== User: ").append(user.getName()).append(" === \n\n");
        sb.append("=== Exercise List ===\n\n");
        for (Exercise e : suggestedList) {
            sb.append(e.toString()).append("\n");
        }
        return sb.toString();
    }
}
