package org.example;

import java.util.Arrays;

public class Main {

    public static int binaryFinder(int[] pole, int cislo){
        int low = 0;
        int high = pole.length - 1;

        while (low <= high){
            int mid = low + (high - low) / 2;
            if (pole[mid] == cislo){
                return mid;
            } else if (pole [mid] <cislo) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }

            }
        return -1;

        }



    static void main() {
        int[] cisla = {2,4,6,8,19,7,3,31,12,33,88,359,99,33,21};
        Arrays.sort(cisla);

        int index = binaryFinder(cisla,359);
        if (index != -1){
            System.out.println("Hledané číslo se nachází na indexu" + " " + index + ".");
        } else {
            System.out.println("Hledané číslo se v poli nenachází.");
        }

        }
    }

