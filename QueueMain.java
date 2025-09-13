/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Queue;

/**
 *
 * @author AGUSTINUS WISIK WIDHI CAHYO PUSPO SUSENO
 */
public class QueueMain {

    public static void main(String[] args) {
        Queue obj = new Queue(7);

        obj.enqueue(26);
        obj.enqueue(15);
        obj.enqueue(8);
        obj.enqueue(14);

        obj.cetak();
        System.out.println("Elements amount before dequeue: "+obj.Size());
        
        try {
            System.out.println("\n"+obj.dequeue());
            System.out.println(obj.dequeue());
            System.out.println(obj.dequeue());
            System.out.println(obj.dequeue());
            System.out.println(obj.dequeue());
        } catch (Exception e) {
            System.out.println("No Queue!");
        }
        System.out.println("\nElements amount after dequeue: "+obj.Size());
    }
}
