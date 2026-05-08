package org.example.Collectionmapping;

import java.lang.reflect.Array;
import java.util.function.Function;

public class Main {
        public static <T> T[]arrayMapping(T[]array, Function <T,T> function){

            T[] result = (T[]) Array.newInstance(
                    array.getClass().getComponentType(),
                    array.length
            );

            for (int i = 0; i < array.length; i++) {
                result[i] = function.apply(array[i]);
            }

            return result;
        }

        public static void main (String[]args){

            Integer[] numbers = {1, 2, 3, 4};
            Integer[] doubled = arrayMapping(numbers, o -> o * 2);

            for (Integer n : doubled) {
                System.out.println(n);
            }
        }
    }
