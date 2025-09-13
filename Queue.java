/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Queue;

import java.util.NoSuchElementException;

/**
 *
 * @author AGUSTINUS WISIK WIDHI CAHYO PUSPO SUSENO
 */
public class Queue {
    private int[] elemen;
    private int front;
    private int rear;
    private int size;
    
    public Queue(){
        this.front = 0;
        this.rear = 0;
        this.size = 0;
        this.elemen = new int [7];
    }
    
    public Queue(int elemen){
        this.elemen = new int[elemen];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }
    
    public boolean enqueue(int x){
        if (size == this.elemen.length){
            return false;
        }else{
            this.elemen[rear] = x;
        }
        rear++;
        
        if(rear == this.elemen.length){
            rear = 0;
        }else{
            size++;
        }
        return true;
    }
    
    public int dequeue(){
        int temp = 0;
        if (isEmpty()){
            throw new NoSuchElementException();
        } else {
            temp = elemen[front];
        }
        front++;
        size--;
        
        if (front == elemen.length){
            front = 0;
        }
        return temp;
    }
    
    public int Size() {
        return size;
    }

    public boolean isEmpty() {
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }
  
    public String cetak() {
        String ct = "[ ";
        for (int i = 0; i <= front; i++) {
            ct += elemen[i] + " ";
        }
        ct += "]";
        return ct;
    }
}
