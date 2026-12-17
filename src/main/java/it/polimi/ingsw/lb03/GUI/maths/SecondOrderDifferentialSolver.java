package it.polimi.ingsw.lb03.GUI.maths;

import it.polimi.ingsw.lb03.GUI.gameManagers.InputManager;
import it.polimi.ingsw.lb03.GUI.gameManagers.TimeManager;

/**
 * Math class for computing the solution of the second order differential equation: <br><br>
 * y + k1 * y' + k2 * y'' = x + k3 * x'  <br><br>
 * for y, using Semi-implicit Euler method
 */
public class SecondOrderDifferentialSolver {
    private float k1, k2, k3;

    /**
     * State variable
     */
    private Vector2 y, yd;

    /**
     * Input last frame
     */
    private Vector2 xp;

    /**
     * Creates a new second order system
     *
     * @param f  System's frequency
     * @param z  Complex pole damping ratio
     * @param r  Derivative of the step response in 0
     * @param x0 Initial position
     */
    public SecondOrderDifferentialSolver(float f, float z, float r, Vector2 x0) {
        this.k2 = 1 / (float) Math.pow(2 * Math.PI * f, 2);
        this.k1 = z * 2 * (float) Math.sqrt(k2);
        this.k3 = r * k1 / 2;

        xp = x0;
        y = x0;
        yd = Vector2.zero;
    }

    public Vector2 solve(float T, Vector2 x) {
        // Approx x derivative
        Vector2 xd = Vector2.sub(x, xp).div(T);
        xp = x;

        // Approx velocity integration for the new position
        y = Vector2.add(y, yd.mul(T));

        //Approx acceleration integration for new velocity
        yd = Vector2.add(yd, Vector2.add(x, xd.mul(k3), y.flip(), yd.mul(k1).flip()).mul(T / k2));

        return y;
    }

}
