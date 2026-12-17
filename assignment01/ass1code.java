package mpjass1;

import java.util.Scanner;

class FoodSubscription {

    // pvt data members
    private int subscriberId;
    private String planType;
    private int totalMeals;
    private int mealsUsed;
    private int validityDays;

    // constructor
    public FoodSubscription(int subscriberId, String planType, int totalMeals, int validityDays) {
        this.subscriberId = subscriberId;
        this.planType = planType;
        this.totalMeals = totalMeals;
        this.validityDays = validityDays;
        this.mealsUsed = 0;
    }

    // use meals
    public void useMeals(int meals) {

        if (meals <= 0) {
            System.out.println("Invalid meal count. Meals must be greater than 0.");
        }
        else if (mealsUsed + meals > totalMeals) {
            System.out.println("Cannot use meals. Not enough meals remaining.");
        }
        else {
            mealsUsed = mealsUsed + meals;
            System.out.println(meals + " meals used successfully.");
        }
    }

    // calculate remaining meals
    public int getRemainingMeals() {

        int remaining = totalMeals - mealsUsed;

        if (remaining < 0) {
            return 0;
        }
        else {
            return remaining;
        }
    }

    // display details
    public void displayDetails() {
        System.out.println("\nSubscription Details:");
        System.out.println("subscriber ID: " + subscriberId);
        System.out.println("plan type: " + planType);
        System.out.println("total meals: " + totalMeals);
        System.out.println("validity (days): " + validityDays);
        System.out.println("remaining meals: " + getRemainingMeals());
    }
}


public class mpjass1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("enter subscriber ID: ");
        int id = sc.nextInt();

        System.out.print("enter plan type: ");
        String plan = sc.next();

        System.out.print("enter total meal count: ");
        int meals = sc.nextInt();

        System.out.print("enter validity Period (in days): ");
        int validity = sc.nextInt();

        // constructor used
        FoodSubscription fs = new FoodSubscription(id, plan, meals, validity);

        System.out.print("enter number of meals used: ");
        int usedMeals = sc.nextInt();

        fs.useMeals(usedMeals);
        
        fs.displayDetails();

        sc.close();
    }
}
