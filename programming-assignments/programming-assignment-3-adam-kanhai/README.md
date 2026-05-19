[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/j697JOqK)
# ECSE 250 Assignment 3 Instruction
## Folder Structure

```
├── README.md # This file
└── src/
    ├── main/java/ecse250/assignment3
    │   ├── BlobGoal.java       # todo
    │   ├── BlockGame.java
    │   ├── Block.java          # todo
    │   ├── BlockToDraw.java
    │   ├── GameColors.java
    │   ├── Goal.java
    │   └── PerimeterGoal.java  # todo
    └── test/java/ecse250/assignment3
        └── PublicTest.java
```

## Tasks
After you clone the repository, you should notice that the folder structure of the project is as described above.
You should write the your answer only in:
- **Block.java**
- **PerimeterGoal.java**
- **BlobGoal.java**

**Do not change any of the starter code that is given to you**. Add code only where instructed, namely in the “ADD YOUR CODE HERE” block. This includes:
- Do not change the folder structure (including the package name) of the starter code. Otherwise, your code may not be compilable.
- If you found that you have to change the folder structure to make it work in IntelliJ, there are probably problems with you IntelliJ setup for the “root of the source code”. Make sure IntelliJ recognizes the `src` folder as the root for your source code. You can check for more information at this link: https://www.jetbrains.com/help/idea/content-roots.html#configure-folders.
- Do not change any given code (e.g., names of the classes or methods, return types or parameters, etc).
- Do not add any additional import statements.
- You can add **private** helper methods.

## Testing, play the block game, and grading


The public tests (in `PublicTest.java`) are provided for you for each part, and it will be used to grade your assignment along with the set of private/hidden tests. Make sure you can pass all public tests!

![Run Public Test](./PublicTest.png)

The other files are used to implement a GUI for the block game. When you finish your implementation, you can use the GUI to test out the game. If you want to launch the GUI, you can run the `main` method of `BlockGame.java`. You can use the play button of IntelliJ too.

![Run block game](./BlockGame.png)
