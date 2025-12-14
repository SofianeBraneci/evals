package com.eval.player;

/**
 * We are implementing a small game in which we have players that can move a certain way.
 * The way a player can move is defined by the method move that takes in a parameter.
 * Depending on the value of that param the player behaves accordingly.
 * <br>
 * Players can change the way they move by specifying a new value when the method is called.
 * <br>
 * 1 - Is the current implementation correct ?
 * <br>
 * 2 - Can we do better ? if yes how can we enhance the code.
 * <br>
 * 3 - What if we want to add to a player more feature like, a shield, powers... How can we do it ?
 */

public class Player {

    public void move(String behave) {

        if(behave.equals("WALK")){
            System.out.println("Player is walking");
        } else if (behave.equals("RUN")) {
            System.out.println("Player is running");
        }else if (behave.equals("FLY")){
            System.out.println("Player is flying");
        }
    }
}
