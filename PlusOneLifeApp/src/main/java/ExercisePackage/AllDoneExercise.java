/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExercisePackage;

import java.util.ArrayList;

public class AllDoneExercise {

    private ArrayList<DoneExercise> doneList;

    public AllDoneExercise() {
        doneList = new ArrayList<>();
    }

    public void addExerciseDone(DoneExercise e) {
        doneList.add(e);
    }

    public ArrayList<DoneExercise> getDoneList() {
        return doneList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("DONE Exercise List {\n");
        for (DoneExercise e : doneList) {
            sb.append(e.toString()).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
}