package com.example.mandelbrot_server.services;

public class ColorMapper {
    /// gets the stability result from stability calculator and maps its result to a color.
    public static int mapColor(int iterations) {
        if (iterations == 0) {
            return 0x000000;
        }
        int color = (iterations * 9) % 256;
        int r = color;
        int g = (color * 2) % 256;
        int b = (color * 3) % 256;
        return (r << 16) | (g << 8) | b;
    }
}
