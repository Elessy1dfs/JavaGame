import java.util.Random;
 
public abstract class Skill {
   protected String name;
   protected int manaCost, minPower, maxPower, cooldown, currentCooldown;
 
   public Skill(String name, int manaCost, int minPower, int maxPower, int cooldown) {
       this.name = name;
       this.manaCost = manaCost;
       this.minPower = minPower;
       this.maxPower = maxPower;
       this.cooldown = cooldown;
       this.currentCooldown = 0;
   }
 
   public String getName() { return name; }
   public int getManaCost() { return manaCost; }
   public int getCooldown() { return currentCooldown; }
   public boolean isReady() { return currentCooldown <= 0; }
   public void reduceCooldown() { if (currentCooldown > 0) currentCooldown--; }
   public void startCooldown() { currentCooldown = cooldown; }
 
   public abstract ActionResult use(Combatant user, Combatant target);
 
   protected int calculatePower() {
       return new Random().nextInt((maxPower - minPower) + 1) + minPower;
   }
}
 
class AttackSkill extends Skill {
   public AttackSkill(String name, int manaCost, int minPower, int maxPower, int cooldown) {
       super(name, manaCost, minPower, maxPower, cooldown);
   }
 
   @Override
   public ActionResult use(Combatant user, Combatant target) {
       user.useMana(manaCost);
       int damage = calculatePower();
       target.takeDamage(damage);
       if (cooldown > 0) startCooldown();
       return new ActionResult(user.getName() + " used " + name, damage, true);
   }
}