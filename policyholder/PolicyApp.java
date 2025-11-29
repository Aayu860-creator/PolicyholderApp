/*How the Application Works (Flow)
User runs the application
A menu is displayed with options
User selects an option

Based on selection, actions are performed:

Add policy
Show all policies
Calculate maturity value by Policy ID
Show high-value policies
Show highest-investment policy
Exit

Menu repeats until user chooses Exit
*/

import java.util.*;

class PolicyHolder {

  private String policyId; 
  private String name; 
  private double investmentAmount;
  private int yearsInForce;

  public PolicyHolder(String policyId, String name, double investmentAmount, int yearsInForce) {
    this.policyId = policyId;
    this.name = name;
    this.investmentAmount = investmentAmount;
    this.yearsInForce = yearsInForce;
  }

  public String getPolicyId() {
    return policyId;
  }

  public String getName() {
    return name;
  }

  public double getInvestmentAmount() {
    return investmentAmount;
  }

  public int getYearsInForce() {
    return yearsInForce;
  }

  public void setPolicyId(String policyId) {
    this.policyId = policyId;
  }

  public void setName(String name) {
    this.name = name;
  }
  public void setInvestmentAmount(double investmentAmount) {
    this.investmentAmount = investmentAmount;
  }

  public void setYearsInForce(int yearsInForce) {
    this.yearsInForce = yearsInForce;
  }

  public void show() {
    System.out.println("------------------------------------");
    System.out.println("Policy ID      : " + policyId);
    System.out.println("Name           : " + name);
    System.out.println("Investment     : " + investmentAmount);
    System.out.println("Years in Force : " + yearsInForce);
    System.out.println("------------------------------------");
  }
}

public class PolicyApp {

  static Scanner sc = new Scanner(System.in);

  public static double calculateMaturityValue(double investmentAmount, int yearsInForce) {
    return investmentAmount * Math.pow(1.08, yearsInForce);
  }

  public static void findHighValuePolicies(List<PolicyHolder> list) {
    System.out.println("\n=== High Value Policies (> 1,00,000) ===");
    boolean found = false;

    for (PolicyHolder p : list) {
      if (p.getInvestmentAmount() > 100000) {
        p.show();
        found = true;
      }
    }

    if (!found) {
      System.out.println("No high-value policies found.");
    }
  }

  public static void highestInvestmentPolicy(List<PolicyHolder> list) {
    if (list.isEmpty()) {
      System.out.println("No policies found.");
      return;
    }
    PolicyHolder max = list.get(0);
    for (PolicyHolder p : list) {
      if (p.getInvestmentAmount() > max.getInvestmentAmount()) {
        max = p;
      }
    }
    System.out.println("\n=== Highest Investment Policy ===");
    max.show();
  }

  public static PolicyHolder getInput() {

    System.out.print("Enter Policy ID      : ");
    String id = sc.nextLine();

    System.out.print("Enter Holder Name    : ");
    String name = sc.nextLine();

    System.out.print("Enter Investment Amt : ");
    double invest = sc.nextDouble();

    System.out.print("Enter Years in Force : ");
    int yrs = sc.nextInt();
    sc.nextLine();

    return new PolicyHolder(id, name, invest, yrs);
  }
  public static void main(String[] args) {
    List<PolicyHolder> store = new ArrayList<>();
    int choice;

    do {
      System.out.println("\n============= POLICY MANAGEMENT SYSTEM =============");
      System.out.println("1. Add New Policy Holder");
      System.out.println("2. Display All Policies");
      System.out.println("3. Calculate Maturity Value (By Policy ID)");
      System.out.println("4. Show High Value Policies (> 1 Lakh)");
      System.out.println("5. Show Highest Investment Policy");
      System.out.println("6. Exit");
      System.out.println("====================================================");
      System.out.print("Enter your choice : ");
      choice = sc.nextInt();
      sc.nextLine();
      switch (choice) {

        case 1:
          store.add(getInput());
          System.out.println("Policy Added Successfully!");
          break;

        case 2:
          if (store.isEmpty())
            System.out.println("No policy data.");
          else {
            System.out.println("\n=== All Policy Holders ===");
            for (PolicyHolder p : store)
              p.show();
          }
          break;

        case 3:
          System.out.print("Enter Policy ID: ");
          String pid = sc.nextLine();

          boolean found = false;
          for (PolicyHolder p : store) {
            if (p.getPolicyId().equalsIgnoreCase(pid)) {
              double mv = calculateMaturityValue(
                  p.getInvestmentAmount(),
                  p.getYearsInForce());
              System.out.println("\nMaturity Value = " + mv);
              found = true;
            }
          }
          if (!found)
            System.out.println("Policy ID not found.");
          break;

        case 4:
          findHighValuePolicies(store);
          break;

        case 5:
          highestInvestmentPolicy(store);
          break;

        case 6:
          System.out.println("Exiting... Thank you!");
          break;

        default:
          System.out.println("Invalid choice!");
      }

    } while (choice != 6);
  }
}
