public class Buffs {
    static AttackModifier atkBuff50() {
        return base -> enemyHp1 -> {
            int afterBase = base.execute(enemyHp1);
            int extraDamage = (int) ((enemyHp1 - afterBase) * 0.5);
            return afterBase - extraDamage;
        };
    }

    static DefendModifier defBuff30() {
        return base -> enemyAtk -> {
            int baseDamage = base.calculateDamageTaken(enemyAtk);
            return (int) (baseDamage * 0.7);
        };
    }

    static InvestigateModifier stealthBuff45() {
        return base -> () -> {
            int baseChance = base.calculateFindChance();
            int bonus = (int) (baseChance * 0.55);
            return Math.min(100, baseChance + bonus);
        };
    }
}
