public class Item {
    private String name;
    private int healAmount;
    private StatModifier modifier;
 
    public Item(String name, int healAmount, StatModifier modifier) {
        this.name = name;
        this.healAmount = healAmount;
        this.modifier = modifier;
    }
 
    public String getName() { return name; } // Fixed the undefined error here
 
    public ActionResult use(Combatant user, Combatant target) {
        if (healAmount > 0) target.heal(healAmount);
        if (modifier != null) target.addModifier(modifier);
        return new ActionResult(user.getName() + " used " + name, healAmount, true);
    }
}