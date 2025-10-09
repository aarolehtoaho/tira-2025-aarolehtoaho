package oy.interact.tira.student;

import java.util.Comparator;

public class FastSort {

	private FastSort() {
		// empty
	}

	////////////////////////////////////
   // FastSort sorting to natural order
   ////////////////////////////////////

   public static <E extends Comparable<E>> void sort(E[] array, int begin, int end) {
      if (end <= begin) {
         return;
      }
      if (begin == end - 1) {
         if (array[begin].compareTo(array[end]) > 0) {
            ArrayUtils.swap(array, begin, end);
         }
         return;
      }

      int middleIndex = begin + (end - begin) / 2;
      E pivotValue = array[middleIndex];

      ArrayUtils.swap(array, middleIndex, end);

      int leftIndex = begin;
      int rightIndex = end - 1;
      while (true) {
         boolean leftUnderPivot = (array[leftIndex].compareTo(pivotValue) <= 0);
         boolean rightOverPivot = (array[rightIndex].compareTo(pivotValue) >= 0);
         if (leftUnderPivot) {
            leftIndex++;
         }
         if (rightOverPivot) {
            rightIndex--;
         }
         if (leftIndex > rightIndex) {
            ArrayUtils.swap(array, end, leftIndex); // Move pivot back
            break;
         }
         if (leftUnderPivot || rightOverPivot) {
            continue;
         }
         if (rightIndex > leftIndex) {
            ArrayUtils.swap(array, leftIndex, rightIndex);
         }
      }

      sort(array, begin, leftIndex - 1);
      sort(array, leftIndex + 1, end);
   }


   ///////////////////////////////////////////////////////
   // FastSort sorting to order determined by the Comparator
   ///////////////////////////////////////////////////////

   public static <E> void sort(E[] array, Comparator<E> comparator) {
      sort(array, 0, array.length - 1, comparator);
   }

   public static <E> void sort(E[] array, int begin, int end, Comparator<E> comparator) {
      if (end <= begin) {
         return;
      }
      if (begin == end - 1) {
         if (comparator.compare(array[begin], array[end]) > 0) {
            ArrayUtils.swap(array, begin, end);
         }
         return;
      }

      int middleIndex = begin + (end - begin) / 2;
      E pivotValue = array[middleIndex];

      ArrayUtils.swap(array, middleIndex, end);

      int leftIndex = begin;
      int rightIndex = end - 1;
      while (true) {
         boolean leftUnderPivot = (comparator.compare(array[leftIndex], pivotValue) <= 0);
         boolean rightOverPivot = (comparator.compare(array[rightIndex], pivotValue) >= 0);
         if (leftUnderPivot) {
            leftIndex++;
         }
         if (rightOverPivot) {
            rightIndex--;
         }
         if (leftIndex > rightIndex) {
            ArrayUtils.swap(array, end, leftIndex); // Move pivot back
            break;
         }
         if (leftUnderPivot || rightOverPivot) {
            continue;
         }
         if (rightIndex > leftIndex) {
            ArrayUtils.swap(array, leftIndex, rightIndex);
         }
      }
      
      sort(array, begin, leftIndex - 1, comparator);
      sort(array, leftIndex + 1, end, comparator);
   }
}
