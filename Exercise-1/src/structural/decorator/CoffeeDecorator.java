package structural.decorator;

// Base Decorator (Must have a reference to the wrapped object)
public abstract class CoffeeDecorator implements Coffee {
    // The object being decorated
    protected final Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    // Delegation: Must implement the interface, but delegates to the wrapped object by default
    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }
}