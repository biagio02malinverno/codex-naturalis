package it.polimi.ingsw.lb03.GUI.maths;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/**
 * two-dimensional floats vector
 **/
public class Vector2 implements Serializable, Comparable<Vector2> {
    /**
     * vector component
     **/
    public final float x, y;

    /**
     * const vector with x=0, y=0
     **/
    public static final Vector2 zero = new Vector2(0, 0);

    public Vector2(float x, float y) {
        this.x = x;
        this.y = y;
    }


    /**
     * @return magnitude of the vector (its size)
     **/
    public float magnitude() {
        return (float) Math.sqrt(x * x + y * y);
    }

    /**
     * @return a normalized copy of the current vector
     **/
    public Vector2 normalized() {
        float magnitude = magnitude();
        if (magnitude == 0)
            return zero;

        return new Vector2(x / magnitude, y / magnitude);
    }

    public Vector2 hadamardProd(Vector2 vector) {
        return new Vector2(this.x * vector.x, this.y * vector.y);
    }

    public Vector2 hadamardDiv(Vector2 vector) {
        return new Vector2(this.x / vector.x, this.y / vector.y);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vector2 other = (Vector2) obj;
        return other.x == this.x && other.y == this.y;
    }

    /**
     * @return a copy of the current vector with the y component sign changed
     **/
    public Vector2 flipY() {
        return new Vector2(x, -y);
    }

    public Vector2 flip() {
        return new Vector2(-x, -y);
    }

    /**
     * @return a copy of the current vector multiplied by the scalar float k
     **/
    public Vector2 mul(float k) {
        return new Vector2(k * x, k * y);
    }

    /**
     * @return a copy of the current vector divided by the scalar float k
     **/
    public Vector2 div(float k) {
        return new Vector2(x / k, y / k);
    }


    /**
     * @return the result of the sum a+b
     **/
    public static Vector2 add(Vector2 a, Vector2 b) {
        return new Vector2(a.x + b.x, a.y + b.y);
    }

    public static Vector2 add(Vector2... vector2s) {
        return Arrays.stream(vector2s).reduce(Vector2.zero, Vector2::add);
    }

    /**
     * @return the result of the difference a-b
     **/
    public static Vector2 sub(Vector2 a, Vector2 b) {
        return new Vector2(a.x - b.x, a.y - b.y);
    }

    /**
     * @return true iff the current vector defines a position inside
     * the triangle composed by the given vertices
     **/
    public boolean isInsideRectangle(Vector2 topLeftVertex, Vector2 bottomRightVertex) {
        return x >= topLeftVertex.x && x <= bottomRightVertex.x
                && y >= topLeftVertex.y && y <= bottomRightVertex.y;
    }

    @Override
    public String toString() {
        return "Vector2{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    @Override
    public int compareTo(Vector2 o) {
        if (this.y == o.y) {
            return Float.compare(this.x, o.x);
        }
        return Float.compare(this.y, o.y);
    }
}
