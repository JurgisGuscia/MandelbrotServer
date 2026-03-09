package com.example.mandelbrot_server.services;
import com.example.mandelbrot_server.models.RequestData;
import com.example.mandelbrot_server.models.ResponseData;

import java.awt.image.BufferedImage;

public class MandelbrotService {

    public static ResponseData generate(RequestData requestData){
        long start, end, timeMs;
        long[] runTimes = new long[5];

        ///  warm up round
        ImageBuffer bufferWarmUp = new ImageBuffer(requestData.getWidth(), requestData.getHeight());
        BufferedImage imageWarmUp = bufferWarmUp.getImage();
        int[] rowsToThreadsMapWarmUp = CalculationAreaDivider.calculateMaxRowsPerThread(16, requestData);
        MandelbrotCalculator.calculate(rowsToThreadsMapWarmUp, imageWarmUp, requestData);

        /// run with 1 thread #####################################################
        ImageBuffer buffer1 = new ImageBuffer(requestData.getWidth(), requestData.getHeight());
        BufferedImage image1 = buffer1.getImage();
        int[] rowsToThreadsMap1 = CalculationAreaDivider.calculateMaxRowsPerThread(1, requestData);
        start = System.nanoTime();
        MandelbrotCalculator.calculate(rowsToThreadsMap1, image1, requestData);
        end = System.nanoTime();
        timeMs = (end - start) / 1_000_000;
        runTimes[0] = timeMs;

        /// run with 2 threads #####################################################
        ImageBuffer buffer2 = new ImageBuffer(requestData.getWidth(), requestData.getHeight());
        BufferedImage image2 = buffer2.getImage();
        int[] rowsToThreadsMap2 = CalculationAreaDivider.calculateMaxRowsPerThread(2, requestData);
        start = System.nanoTime();
        MandelbrotCalculator.calculate(rowsToThreadsMap2, image2, requestData);
        end = System.nanoTime();
        timeMs = (end - start) / 1_000_000;
        runTimes[1] = timeMs;

        /// run with 4 threads #####################################################
        ImageBuffer buffer4 = new ImageBuffer(requestData.getWidth(), requestData.getHeight());
        BufferedImage image4 = buffer4.getImage();
        int[] rowsToThreadsMap4 = CalculationAreaDivider.calculateMaxRowsPerThread(4, requestData);
        start = System.nanoTime();
        MandelbrotCalculator.calculate(rowsToThreadsMap4, image4, requestData);
        end = System.nanoTime();
        timeMs = (end - start) / 1_000_000;
        runTimes[2] = timeMs;

        /// run with 8 threads #####################################################
        ImageBuffer buffer8 = new ImageBuffer(requestData.getWidth(), requestData.getHeight());
        BufferedImage image8 = buffer8.getImage();
        int[] rowsToThreadsMap8 = CalculationAreaDivider.calculateMaxRowsPerThread(8, requestData);
        start = System.nanoTime();
        MandelbrotCalculator.calculate(rowsToThreadsMap8, image8, requestData);
        end = System.nanoTime();
        timeMs = (end - start) / 1_000_000;
        runTimes[3] = timeMs;

        /// run with 16 threads #####################################################
        ImageBuffer buffer16 = new ImageBuffer(requestData.getWidth(), requestData.getHeight());
        BufferedImage image16 = buffer16.getImage();
        int[] rowsToThreadsMap16 = CalculationAreaDivider.calculateMaxRowsPerThread(16, requestData);
        start = System.nanoTime();
        MandelbrotCalculator.calculate(rowsToThreadsMap16, image16, requestData);
        end = System.nanoTime();
        timeMs = (end - start) / 1_000_000;
        runTimes[4] = timeMs;

        return new ResponseData(buffer16.convertToPng(), runTimes);
    }
}
