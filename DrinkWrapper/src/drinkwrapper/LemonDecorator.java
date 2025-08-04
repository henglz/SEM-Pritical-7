/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package drinkwrapper;

/**
 *
 * @author admin
 */
public class LemonDecorator extends DrinksDecorator{
    public LemonDecorator(TopUp tp){
        super(tp);
    }
    
    @Override
    public String addedIngredient(){
        return TopUpDrinks.addedIngredient()+ " added lemon";
    }
    
}
