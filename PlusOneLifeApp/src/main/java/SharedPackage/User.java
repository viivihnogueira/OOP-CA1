/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SharedPackage;

/**
 *
 * @author matheus
 */
public class User {

    private String name;
    private int age;
    private String gender;                      /// "Male" or "Female"
    private double height;                      /// meters
    private double weight;                      /// kgs
    private String fitnessGoal;                 /// "Lose Weight", "Build Muscle"
    private String foodPreference;              /// "Carnivore", "Vegetarian", "Vegan"

    public User(String name, int age, String gender, double height, double weight,
            String fitnessGoal) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.height = height;
        this.weight = weight;
        this.fitnessGoal = fitnessGoal;
        this.foodPreference = foodPreference;               /// update VIVI

    }

    // Getters e Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getFitnessGoal() {
        return fitnessGoal;
    }

    public void setFitnessGoal(String fitnessGoal) {
        this.fitnessGoal = fitnessGoal;
    }

    public String getFoodPreference() {
        return foodPreference;
    }

    public void setFoodPreference(String foodPreference) {
        this.foodPreference = foodPreference;
    }

    @Override
    public String toString() {
        return "User {\n"
                + "   name = '" + name + "'\n"
                + "   age = " + age + "\n"
                + "   gender = '" + gender + "'\n"
                + "   height = " + height + " m\n"
                + "   weight = " + weight + " kg\n"
                + "   fitnessGoal = '" + fitnessGoal + "'\n"
                + "   foodPreference = '" + foodPreference + "'\n"
                + "}";
    }
}
