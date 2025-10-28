abstract class BiModes{

    public enum BiOperatorModes {
        normal, add, minus, multiply, divide , xpowerofy 
    }
    abstract Double calculateBiImpl(double num1,double num2);
}