public class ActionResult {
    private String description;
    private int value;
    private boolean isHit;
 
    public ActionResult(String desc, int val, boolean hit) {
        this.description = desc;
        this.value = val;
        this.isHit = hit;
    }
 
    @Override
    public String toString() {
        return description + (isHit ? " (Amount: " + value + ")" : " (MISS)");
    }
}