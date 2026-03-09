package com.example.mandelbrot_server.services;
import com.example.mandelbrot_server.models.RequestData;
import java.awt.image.BufferedImage;

public class MandelbrotCalculator {

    public static double[] pixelToComplex(int pixelIndex, RequestData requestData) {
        int width = requestData.getWidth();
        int x = pixelIndex % width;
        int y = pixelIndex / width;
        double cx = requestData.getCenterX() + (x - width / 2.0) / requestData.getZoom();
        double cy = requestData.getCenterY() + (y - requestData.getHeight() / 2.0) / requestData.getZoom();
        return new double[]{cx, cy};
    }

    public static void renderRows(int startRow, int endRow, BufferedImage image, RequestData requestData){
        int[] pixels = ((java.awt.image.DataBufferInt) image.getRaster().getDataBuffer()).getData();

        int startPixel = startRow * requestData.getWidth();
        int endPixel = endRow * requestData.getWidth();
        for(int i = startPixel; i < endPixel; i++) {
            double[] complexNumber = pixelToComplex(i, requestData);
            int complexNumberStability = StabilityCalculator.calculateStability(complexNumber, 2000);
            int rgb = ColorMapper.mapColor(complexNumberStability);
            pixels[i] = rgb;
        }
    }

    public static void calculate(int[] threadMap, BufferedImage image, RequestData requestData){
        /// launch threads and initiate calculations
        Thread[] threads = new Thread[threadMap.length];
        int currentStartRow = 0;
        for (int i = 0; i < threadMap.length; i++) {
            int rows = threadMap[i];
            int startRow = currentStartRow;
            int endRow = startRow + rows;
            threads[i] = new Thread(() -> {
                renderRows(startRow, endRow, image, requestData);
            });
            threads[i].start();
            currentStartRow = endRow;
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
