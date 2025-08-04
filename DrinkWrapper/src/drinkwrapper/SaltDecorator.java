/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package drinkwrapper;

/**
 *
 * @author admin
 */
public class SaltDecorator extends DrinksDecorator{
    public SaltDecorator(TopUp tp){
        super(tp);
    }
    
    @Override 
    public String addedIngredient(){
        return TopUpDrinks.addedIngredient()+" and salt";
    }
    
}
