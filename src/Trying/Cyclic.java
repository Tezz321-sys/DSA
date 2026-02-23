package Trying;

import java.util.Arrays;

public class Cyclic {
    public static void main(String[] args) {
        int[] arr={91, 24, 68, 12, 47, 59, 84, 6};
        cycleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void cycleSort(int[] array) {
        int pos;
        int item;
        int temp;

        for (int cycleStart = 0; cycleStart < array.length - 1; cycleStart++) {
            item = array[ cycleStart ];
            pos = cycleStart;

            for (int i = cycleStart + 1; i < array.length; i++) {
                if (array[ i ] < item)
                    pos++;
            }

            if (pos == cycleStart)
                continue;

            while (item == array[ pos ])
                pos++;

            if (item != array[ pos ]) {
                temp = array[ pos ];
                array[ pos ] = item;
                item = temp;
            }

            while (pos != cycleStart) {
                pos = cycleStart;

                for (int i = cycleStart + 1; i < array.length; i++) {
                    if (array[ i ] < item)
                        pos++;
                }

                while (item == array[ pos ])
                    pos++;

                if (item != array[ pos ]) {
                    temp = array[ pos ];
                    array[ pos ] = item;
                    item = temp;
                }
            }
        }
    }
}
