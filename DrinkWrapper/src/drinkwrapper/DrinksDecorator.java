/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package drinkwrapper;

/**
 *
 * @author admin
 */
abstract class DrinksDecorator implements TopUp{
    protected TopUp TopUpDrinks;
    
    public DrinksDecorator(TopUp tp){
        this.TopUpDrinks = tp;
    }
    
    public String addIntredient(){
        return TopUpDrinks.addedIngredient();
    }
}
