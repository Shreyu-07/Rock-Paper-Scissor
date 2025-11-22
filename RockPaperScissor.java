import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {
            public static void main(String[] args) throws Exception {
                        Random random = new Random();
                        Scanner scr = new Scanner(System.in);
                        System.out.println();
                        System.out.println();
                        System.out.println("Hi welcome to the world of \n Rock, Paper, Scissor");
                        for (int i = 0; i <= 7; i++) {
                                    System.out.print("-".repeat(i));
                        }
                        System.out.println();
                        List<String> list = new ArrayList<>();
                        // String[] arr = {"Rock","Paper","Scissor"};
                        list.add("Rock");
                        list.add("Paper");
                        list.add("Scissor");
                        // ["Rock","Paper","Scissor"]
                        System.out.println("Enter the option 1 or 2 or 3 where the opptions are as follows");
                        System.out.println("\n1) Rock \n 2) Paper \n 3) Scissor \n");
                        System.out.println();
                        int cScore = 0;
                        int uScore = 0;
                        int dScore = 0;
                        do {
                                    int guss = random.nextInt(list.size());
                                    String computerResponce = list.get(guss);
                                    System.out.print("Enter the opptions : ");
                                    int userResponce = scr.nextInt();
                                    String temp = "";
                                    if (userResponce == 1) {
                                                temp = "Rock";
                                    } else if (userResponce == 2) {
                                                temp = "Paper";
                                    } else if (userResponce == 3) {
                                                temp = "Scissor";
                                    }
                                    System.out.println();
                                    System.out.println("Your responce is : " + temp);
                                    Thread.sleep(2000);
                                    System.out.println();
                                    System.out.println("Computer responce is : " + computerResponce);
                                    Thread.sleep(2000);
                                    System.out.println();
                                    if (computerResponce == temp) {
                                                System.out.println("Cool brooo...!! very rare its Draw...!!!");
                                                dScore++;
                                    } else if (computerResponce == "Rock") {
                                                if (temp == "Paper") {
                                                            System.out.println("You Win");
                                                            uScore++;
                                                } else if (temp == "Scissor") {
                                                            System.out.println("Computer Win");
                                                            cScore++;
                                                }
                                    } else if (computerResponce == "Paper") {
                                                if (temp == "Scissor") {
                                                            System.out.println("You Win");
                                                            uScore++;
                                                } else if (temp == "Rock") {
                                                            System.out.println("Computer Win");
                                                            cScore++;
                                                }
                                    } else if (computerResponce == "Scissor") {
                                                if (temp == "Rock") {
                                                            System.out.println("You Win");
                                                            uScore++;
                                                } else if (temp == "Paper") {
                                                            System.out.println("Computer Win");
                                                            cScore++;
                                                }
                                    }
                                    Thread.sleep(1000);
                                    System.out.println();
                                    System.out.println("------------------------------------------------------- \n");
                                    System.out.print("Do you want to continue (Y/N) : ");
                                    String agreement = scr.next().toLowerCase();
                                    System.out.println();
                                    System.out.println("------------------------------------------------------- \n");
                                    if (agreement.equals("n")) {
                                                System.out.println("The results are: ");
                                                System.out.println("-------------------------------------------------------");
                                                System.out.println();
                                                System.out.println("Total Number of MATCHS : "
                                                                        + (cScore + uScore + dScore));
                                                System.out.println("The number of time YOU won : " + uScore);
                                                System.out.println("The number of time COMPUTER won : " + cScore);
                                                System.out.println("The number of time DRAW : " + dScore);
                                                System.out.println();
                                                System.out.println("-------------------------------------------------------");
                                                System.out.println();
                                                System.out.println("Thank you visit again");
                                                break;
                                    } else if (agreement.equals("y")) {
                                                continue;
                                    } else {
                                                System.out.println("You have enterd the wrong input");
                                    }
                                    System.out.println();
                                    scr.close();
                        } while (true);
            }
}
