package com.example.mandelbrot_server.models;

public class RequestData {
    /// PDO for request data storing
    private int width;
    private int height;
    private double centerX;
    private double centerY;
    private double zoom;
    private int maxIterations;

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public double getCenterX() {
        return centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public double getZoom() {
        return zoom;
    }

    public int getMaxIterations() {
        return maxIterations;
    }
}
