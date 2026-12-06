package src.sim;

import java.util.ArrayList;

import src.Constants;
import src.Settings;
import src.Type;

public class ChargeSource {
    //instance vars
    private double[] pos;
    private double charge;
    private double len;
    private double startAngle;
    private double arcAngle;
    private double radius;

    public Type t;

    /**
     * Constructor for new point charge
     * @param x X position
     * @param y Y position
     * @param charge Charge of particle
     */
    public ChargeSource(double x, double y, double charge) {
        pos = new double[2];
        pos[0] = x;
        pos[1] = y;
        this.charge = charge * Math.pow(10, -9);

        t = Type.POINT;
    }

    public ChargeSource(double x, double y, double charge, double len) {
        pos = new double[2];
        pos[0] = x;
        pos[1] = y;
        this.charge = charge * Math.pow(10, -9);

        this.len = len*Settings.scale;

        t = Type.LINE;
    }

    public ChargeSource(double x, double y, double charge, double startAngle, double arcAngle, double radius) {
        pos = new double[2];
        pos[0] = x;
        pos[1] = y;
        this.charge = charge * Math.pow(10, -9);

        this.startAngle = startAngle;
        this.arcAngle = arcAngle;
        this.radius = radius*Settings.scale;

        t = Type.ARC;
    }

    /**
     * Get X position in pixels
     */
    public int getX() {
        return (int)(pos[0] * Settings.scale + Settings.xSize/2);
    }

    /**
     * Get Y position in pixels
     */
    public int getY() {
        return (int)(pos[1] * -1 * Settings.scale + Settings.ySize/2);
    }

    /**
     * Gets X position in meters
     */
    public double getXMeters() {
        return pos[0];
    }

    /**
     * Gets Y position in meters
     */
    public double getYMeters() {
        return pos[1];
    }

    /**
     * Returns value of charge
     */
    public double getCharge() {
        return charge;
    }

    public double getLen() {
        return len;
    }

    public double getLenMeters() {
        return len/Settings.scale;
    }

    public double getAngle(int n) {
        if (n == 0) { return startAngle; }
        return arcAngle;
    }

    public double getRadius() {
        return radius;
    }

    public double getRadiusMeters() {
        return radius/Settings.scale;
    }

    public String toString() {
        String str = "pos: [" + pos[0] + ", " + pos[1] + "] - ";
        str += charge;
        if (t == Type.LINE) { str += " - " +  len; }
        if (t == Type.ARC) { str += " - " + startAngle + " -> " + arcAngle + " - " + radius; }
        return str;
    }

    public static double[] getEField(double[] s) {
        ArrayList<double[]> vectors = new ArrayList<>();

        double r;

        //loop over all charges present
        for (ChargeSource c : Main.charges) {
            double[] tempVector = new double[2];

            if (c.t == Type.POINT) {
                //get distance
                r = Math.sqrt( Math.pow( c.getXMeters() - s[0], 2) + Math.pow( c.getYMeters() - s[1], 2) );
                //store values
                tempVector[0] = -1 * (Constants.k * c.getCharge()) / (r*r);
                tempVector[1] = Math.atan( (s[1] - c.getYMeters()) / (s[0] - c.getXMeters()) );
            
                //correct directions
                if (s[0] >= c.getXMeters()) { tempVector[0] *= -1; }
            }

            if (c.t == Type.LINE) {
                double step = 0.05;
                ArrayList<double[]> complexVector = new ArrayList<>();

                for (double x = step + c.getXMeters()-c.getLenMeters()/2; x <= c.getXMeters()+c.getLenMeters()/2; x += step) {
                    tempVector = new double[2];

                    tempVector[0] = -1 / ( Math.pow( x - s[0], 2) + Math.pow( c.getYMeters() - s[1], 2) );
                    tempVector[0] *= Constants.k * c.getCharge() / c.getLenMeters() * step;
                    
                    tempVector[1] = Math.atan( (s[1] - c.getYMeters()) / (s[0] - x) );
                    if (s[0] >= x) { tempVector[0] *= -1; }

                    complexVector.add(tempVector);
                }

                tempVector = sumVectors(complexVector);
            }

            if (c.t == Type.ARC) {
                double step = 0.05;
                ArrayList<double[]> complexVector = new ArrayList<>();

                for (double theta = c.getAngle(0); theta <= c.getAngle(0)+c.getAngle(1); theta += step) {
                    tempVector = new double[2];
                    double x = c.getXMeters() + c.getRadiusMeters()*Math.cos(theta);
                    double y = c.getYMeters() + c.getRadiusMeters()*Math.sin(theta);

                    tempVector[0] = -1 / ( Math.pow( x - s[0], 2) + Math.pow( y - s[1], 2) );
                    tempVector[0] *= Constants.k * c.getCharge() / (c.getRadiusMeters() * c.getAngle(1));

                    tempVector[1] = Math.atan( (s[1] - y) / (s[0] - x) );
                    if (s[0] >= x) { tempVector[0] *= -1; }

                    complexVector.add(tempVector);
                }

                tempVector = sumVectors(complexVector);
            }
            
            vectors.add(tempVector);
        }
        return sumVectors(vectors);
    }

    public static double getPotential(double[] s) {
        double v = 0;
        double r;

        //loop over all charges
        for (ChargeSource c : Main.charges) {
            if (c.t == Type.POINT) {
                r = Math.sqrt( Math.pow( c.getXMeters() - s[0], 2) + Math.pow( c.getYMeters() - s[1], 2) );
                v += (Constants.k * c.getCharge()) / r;
            }

            if (c.t == Type.LINE) {
                double step = 0.05;
                for (double x = step + c.getXMeters()-c.getLenMeters()/2; x <= c.getXMeters()+c.getLenMeters()/2; x += step) {
                    r = Math.sqrt( Math.pow( x - s[0], 2) + Math.pow( c.getYMeters() - s[1], 2) );
                    v += (Constants.k * c.getCharge()) / (c.getLenMeters() * r);
                }
            }

            if (c.t == Type.ARC) {
                double step = 0.05;
                for (double theta = c.getAngle(0); theta <= c.getAngle(0)+c.getAngle(1); theta += step) {
                    double x = c.getXMeters() + c.getRadiusMeters()*Math.cos(theta);
                    double y = c.getYMeters() + c.getRadiusMeters()*Math.sin(theta);

                    r = Math.sqrt( Math.pow( x - s[0], 2) + Math.pow( y - s[1], 2) );
                    v += (Constants.k * c.getCharge()) / (c.getRadiusMeters() * c.getAngle(1) * r);
                }
            }
        }

        return v;
    }
    
    public static double[] sumVectors(ArrayList<double[]> vectors) {
        //check for empty vectors array
        if (vectors.size() == 0) { return new double[2]; }

        //sum vectors
        double[] resultant = vectors.get(0);
        vectors.remove(0);

        double rX, rY, vX, vY;

        for (double[] v : vectors) {
            //break into components
            rX = resultant[0] * Math.cos(resultant[1]);
            rY = resultant[0] * Math.sin(resultant[1]);
            vX = v[0] * Math.cos(v[1]);
            vY = v[0] * Math.sin(v[1]);

            rX += vX;
            rY += vY;

            //get angle
            resultant[1] = Math.atan( rY / rX );
            //get magnitude
            resultant[0] = Math.sqrt( Math.pow(rX, 2) + Math.pow(rY, 2));
            if (rX < 0) {
                resultant[0] *= -1;
            }
        }
        return resultant;
    }
}
