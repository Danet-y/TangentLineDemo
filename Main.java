
import java.util.*;
abstract class Particle {
    String name;

    public Particle(String name) {
        this.name = name;
    }

    abstract double getX(double t);

    abstract double getY(double t);

    abstract double getDxDt(double t);

    abstract double getDyDt(double t);

    public void printTangentLineInfo(double t) {
        double x0 = getX(t);
        double y0 = getY(t);
        double dx = getDxDt(t);
        double dy = getDyDt(t);
        String slopeStr;
        double slope = 0;
        boolean isVertical = false;

        if (Math.abs(dx) < 0.0001) {
            isVertical = true;
            slopeStr = "Undefined (Vertical)";
        } else {
            slope = dy / dx;
            slopeStr = String.format("%.2f", slope);
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("Particle: %s | Time(t): %.1f\n", name, t);
        System.out.printf("Position (x, y): (%.2f, %.2f)\n", x0, y0);
        System.out.printf("Velocity Vector V(t) = (x', y'): (%.2f, %.2f)\n", dx, dy);

        if (isVertical) {
            System.out.printf("Tangent Equation: x = %.2f\n", x0);
        } else {
            double b = y0 - (slope * x0);
            String sign = (b >= 0) ? "+" : "";
            System.out.printf("Tangent Slope (m): %s\n", slopeStr);
            System.out.printf("Tangent Equation: y = %.2fx %s %.2f\n", slope, sign, b);
        }
    }
}

class Particle1 extends Particle {
    public Particle1() { super("Particle 1 (x=t, y=t^2)"); }

    @Override double getX(double t) { return t; }
    @Override double getY(double t) { return Math.pow(t, 2); }

    @Override double getDxDt(double t) { return 1; }
    @Override double getDyDt(double t) { return 2 * t; }
}

class Particle2 extends Particle {
    public Particle2() { super("Particle 2 (x=-t, y=t^2)"); }

    @Override double getX(double t) { return -t; }
    @Override double getY(double t) { return Math.pow(t, 2); }

    @Override double getDxDt(double t) { return -1; }
    @Override double getDyDt(double t) { return 2 * t; }
}

class Particle3 extends Particle {
    public Particle3() { super("Particle 3 (x=-t/2, y=t^2/4)"); }

    @Override double getX(double t) { return -t / 2.0; }
    @Override double getY(double t) { return Math.pow(t, 2) / 4.0; }

    @Override double getDxDt(double t) { return -0.5; }
    @Override double getDyDt(double t) { return t / 2.0; }
}

public class Main {
    public static void main(String[] args) {
        List<Particle> particles = new ArrayList<>();
        particles.add(new Particle1());
        particles.add(new Particle2());
        particles.add(new Particle3());

        double[] timeSteps = {1.0, 2.0, 3.0, 4.0};

        System.out.println("=== Tangent Line Concept 3 Particles ===");

        for (Particle p : particles) {
            System.out.println("\n##################################################");
            System.out.println(": " + p.name);
            for (double t : timeSteps) {
                p.printTangentLineInfo(t);
            }
        }
    }
}
