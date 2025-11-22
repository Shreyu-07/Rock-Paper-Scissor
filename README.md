# 🎮 Rock • Paper • Scissor — Java Console Game

Welcome to the **ultimate battle of instincts, strategy, and pure luck!**
This is a Java-based **Rock–Paper–Scissor** console game where you challenge the computer in a thrilling match-up!

🔥 **Test your reflexes.**
🧠 **Outsmart the computer.**
🏆 **Keep track of wins, losses & draws.**

---

## 🚀 Features

✨ **Smooth Console Gameplay**
✨ **Randomized Computer Moves**
✨ **Live Score Tracking**
✨ **Game Loop (Play as long as you want!)**
✨ **Stylish Loading Effects with Thread.sleep()**
✨ **Easy to Play — Just Enter 1, 2, or 3**

---

## 🎯 Game Controls

Choose one of the following:

| Option | Move       |
| ------ | ---------- |
| `1`    | 🪨 Rock    |
| `2`    | 📄 Paper   |
| `3`    | ✂️ Scissor |

---

## 🕹️ How the Game Works?

* You enter your choice (1–3)
* Computer randomly selects one option
* Game compares both
* Win / Lose / Draw result is shown
* Scoreboard updates after every round
* You decide whether to **Continue (Y)** or **Quit (N)**

---

## 📊 Scoreboard & Results

At the end of your session, the game displays:

* 🎖️ Total Matches Played
* 🧍‍♂️ Your Wins
* 🤖 Computer Wins
* 🤝 Number of Draws

---

## 🧩 Code Snippet (Main Logic)

```java
if (computerResponce.equals(temp)) {
    System.out.println("Cool brooo...!! very rare its Draw...!!!");
    dScore++;
} else if (computerResponce.equals("Rock")) {
    if (temp.equals("Paper")) {
        System.out.println("You Win");
        uScore++;
    } else if (temp.equals("Scissor")) {
        System.out.println("Computer Win");
        cScore++;
    }
}
```

(*Note:* In Java, use `equals()` instead of `==` to compare strings.)

---

## 🛠️ Technologies Used

* **Java 8+**
* `Random` class for computer moves
* `Scanner` for user inputs
* `ArrayList` for storing options
* `Thread.sleep()` for gaming-style delays

---

## 🎮 How to Run?

1. Clone the repo:

```bash
git clone https://github.com/your-username/RockPaperScissor-Java.git
```

2. Navigate into the folder:

```bash
cd RockPaperScissor-Java
```

3. Compile the program:

```bash
javac RockPaperScissor.java
```

4. Run the game:

```bash
java RockPaperScissor
```

---

## 🏆 Gameplay Preview (Console)

```
Hi welcome to the world of 
 Rock, Paper, Scissor
-------
Enter the option 1 or 2 or 3
1) Rock
2) Paper
3) Scissor

Your response is : Rock
Computer response is : Paper
Computer Win
-------------------------------------------------------
Do you want to continue (Y/N) :
```

---

## 🎉 Final Words

Thank you for checking out this project!
If you enjoyed the game, consider giving a ⭐ on GitHub.

👨‍💻 **Created by:** *Shreyas Shridhar Kulkarni*
👨‍💻 **Created by:** *Sonu c*
🎮 *Let the battle begin!*

---
