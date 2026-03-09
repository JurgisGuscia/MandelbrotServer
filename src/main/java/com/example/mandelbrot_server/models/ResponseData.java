package com.example.mandelbrot_server.models;

public class ResponseData {
    private byte[] image;
    private long[] runTimes;

    public ResponseData(byte[] image, long[] runTimes) {
        this.image = image;
        this.runTimes = runTimes;
    }

    public byte[] getImage() {
        return image;
    }

    public long[] getRunTimes() {
        return runTimes;
    }
}