package com.example.mandelbrot_server.services;
import com.example.mandelbrot_server.models.RequestData;
import java.util.Arrays;

public class CalculationAreaDivider {

    public static int[] calculateMaxRowsPerThread(int threadCount, RequestData data){
        int[] rowData = new int[threadCount];
        int rowsPerThread = data.getHeight() / threadCount;
        int remainingRows = data.getHeight() % threadCount;
        Arrays.fill(rowData, rowsPerThread);
        if(remainingRows  != 0){
            for(int i = 0; i < remainingRows; i++){
                rowData[i]+= 1;
            }
        }
        return rowData;
    }
}