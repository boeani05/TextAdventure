public class Character {
    private final int atk;
    private final int def;
    private final int noise;
    private int hp;

    private final AttackAction baseAttack;
    private final DefendAction baseDefend;
    private final InvestigateAction baseInvestigate;

    public Character(int atk, int def, int noise, int hp) {
        this.atk = atk;
        this.def = def;
        this.noise = noise;
        this.hp = hp;

        baseAttack = enemyHp -> enemyHp - this.atk;

        baseDefend = enemyAtk -> (int) (enemyAtk * (1 - (this.def / 100.0)));

        baseInvestigate = () -> 100 - this.noise;
    }

    AttackAction getAttackAction() {
        return baseAttack;
    }

    DefendAction getDefendAction() {
        return baseDefend;
    }

    InvestigateAction getInvestigateAction() {
        return baseInvestigate;
    }

    public int getHp() {
        return this.hp;
    }

    public void applyDamage(int damage) {
        this.hp -= damage;
    }
}
