package oy.interact.tira.student;

import java.util.Comparator;

public class BinSearch {
	private BinSearch() {
		// empty
	}


   ///////////////////////////////////////////
   // Recursive binary search bw indices
   ///////////////////////////////////////////

   /**
    * Does a binary search on the array, returning the index of the found
    * value or -1 if one cannot be found.
    *
    * The array to search, must not be null, nor contain null elements in
    * between fromIndex...toIndex, inclusive. 
    *
    * Array must be sorted in natural order, based on T.compareTo.
    *
    * @param aValue A value to find, must not be null.
    * @param fromArray The array to search, must not be null.
    * @param fromIndex The index to start the search from, inclusive.
    * @param toIndex The index to search to, inclusive.
    * @return The index of the element found, or -1 if one was not found.
    */
   public static <T extends Comparable<T>> int searchRecursively(T aValue, T[] fromArray, int fromIndex,
         int toIndex) {
      if (fromIndex < 0 || toIndex < 0 || fromIndex > toIndex ||
          fromArray == null || aValue == null || toIndex >= fromArray.length) {
         throw new IllegalArgumentException("Invalid arguments");
      }

      if (fromIndex == toIndex) {
         if (aValue.compareTo(fromArray[fromIndex]) == 0) {
            return fromIndex;
         }
         return -1;
      }

      int middleIndex = fromIndex + (toIndex - fromIndex) / 2;
      boolean valueLeftSide = fromArray[middleIndex].compareTo(aValue) >= 0;
      if (valueLeftSide) {
         //assert(toIndex - fromIndex != middleIndex - fromIndex);
         return searchRecursively(aValue, fromArray, fromIndex, middleIndex);
      } else {
         //assert(toIndex - fromIndex != toIndex - middleIndex - 1);
         return searchRecursively(aValue, fromArray, middleIndex + 1, toIndex);
      }
   }

   ///////////////////////////////////////////
   // Binary search using a Comparator
   ///////////////////////////////////////////

   /**
    * Does a binary search on the array, returning the index of the found
    * value or -1 if one cannot be found.
    *
    * The array to search, must not be null, nor contain null elements in
    * between fromIndex...toIndex, inclusive. 
    *
    * Array must be sorted in the same order than the Comparator specifies.
    *
    * @param aValue A value to find, must not be null.
    * @param fromArray The array to search, must not be null.
    * @param fromIndex The index to start the search from, inclusive.
    * @param toIndex The index to search to, inclusive.
    * @param comparator The comparator to use in search.
    * @return The index of the element found, or -1 if one was not found.
    */
   public static <T> int searchRecursively(T aValue, T[] fromArray, int fromIndex,
         int toIndex, Comparator<T> comparator) {
      if (fromIndex < 0 || toIndex < 0 || fromIndex > toIndex || fromArray == null
       || aValue == null || comparator == null || toIndex >= fromArray.length) {
         throw new IllegalArgumentException("Invalid arguments");
      }

      if (fromIndex == toIndex) {
         if (comparator.compare(aValue, fromArray[fromIndex]) == 0) {
            return fromIndex;
         }
         return -1;
      }

      int middleIndex = fromIndex + (toIndex - fromIndex) / 2;
      boolean valueLeftSide = comparator.compare(fromArray[middleIndex], aValue) >= 0;
      if (valueLeftSide) {
         return searchRecursively(aValue, fromArray, fromIndex, middleIndex, comparator);
      } else {
         return searchRecursively(aValue, fromArray, middleIndex + 1, toIndex, comparator);   
      }
   }
}
