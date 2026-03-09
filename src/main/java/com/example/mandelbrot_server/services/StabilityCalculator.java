package com.example.mandelbrot_server.services;

public class StabilityCalculator {
    /// gets the complex number and calculates if its stable or how many iterations till its reaches bounds.
    public static int calculateStability(double[] complexNumber, int maxIterations) {
        double cx = complexNumber[0];
        double cy = complexNumber[1];
        double zx = 0;
        double zy = 0;
        for (int i = 1; i <= maxIterations; i++) {
            double zx2 = zx * zx - zy * zy + cx;
            double zy2 = 2 * zx * zy + cy;
            zx = zx2;
            zy = zy2;
            if (zx * zx + zy * zy > 4) {
                return i;
            }
        }
        return 0;
    }
}
