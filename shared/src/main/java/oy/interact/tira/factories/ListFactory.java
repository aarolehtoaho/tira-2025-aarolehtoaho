package oy.interact.tira.factories;

import java.awt.Point;

import oy.interact.tira.student.LinkedListImplementation;
import oy.interact.tira.util.Car;
import oy.interact.tira.util.LinkedListInterface;

/**
 * This class creates different types of lists implementing the {@code LinkedListInterface} interface.
 * 
 * @author Antti Juustila
 */
public final class ListFactory {

   private ListFactory() {
      // Empty
   }
   
   /**
    * Creates an instance of ListImplementation for String type.
    * @return The list object.
    */
   public static LinkedListInterface<String> createStringLinkedList() {
      return new LinkedListImplementation<>();
   }

   public static LinkedListInterface<Car> createCarLinkedList() {
      return new LinkedListImplementation<>();
   }

   public static LinkedListInterface<Point> createPointLinkedList() {
      return new LinkedListImplementation<>();
   }

}
