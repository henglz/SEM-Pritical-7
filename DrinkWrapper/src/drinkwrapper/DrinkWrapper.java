/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package drinkwrapper;

/**
 *
 * @author admin
 */
public class DrinkWrapper {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        TopUp topup= new Drinks();
        System.out.println("Basic drink is " + topup.addedIngredient());
        
        topup = new LemonDecorator(topup);
        System.out.println("Basic drinks and added ingredient is " + topup.addedIngredient());
        
        topup = new SaltDecorator(topup);
        System.out.println("Basic drinks and added ingredient is " + topup.addedIngredient());
    }
    
}
