import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main ui = new Main();
        ui.turn(scanner);
    }

    private void turn(Scanner scanner) {
        Character hero;
        int heroAtk;
        int heroDef;
        int heroNoise;
        int heroHp;
        int enemyHp;
        int enemyAtk;
        int enemyAfterBase;
        int enemyAfterBuff;
        int damageBase;
        int damageBuff;
        int chanceBase;
        int chanceBuff;

        AttackAction baseAttack;
        AttackAction buffedAttack;
        DefendAction baseDefend;
        DefendAction buffedDefend;
        InvestigateAction baseInvestigate;
        InvestigateAction buffedInvestigate;

        System.out.println("=== Wie viel ATK hat dein Hero? ===");
        heroAtk = scanner.nextInt();
        System.out.println("=== Wie viel DEF hat dein Hero? ===");
        heroDef = scanner.nextInt();
        System.out.println("=== Wie viel NOISE macht dein Hero? ===");
        heroNoise = scanner.nextInt();
        System.out.println("=== Wie viel HP hat dein Hero? ===");
        heroHp = scanner.nextInt();

        hero = new Character(heroAtk, heroDef, heroNoise, heroHp);

        System.out.println("=== Wie viel HP hat dein Gegner? ===");
        enemyHp = scanner.nextInt();
        System.out.println("=== Wie viel ATK hat dein Gegner?");
        enemyAtk = scanner.nextInt();

        baseAttack = hero.getAttackAction();
        buffedAttack = Buffs.atkBuff50().apply(baseAttack);
        baseDefend = hero.getDefendAction();
        buffedDefend = Buffs.defBuff30().apply(baseDefend);
        baseInvestigate = hero.getInvestigateAction();
        buffedInvestigate = Buffs.stealthBuff45().apply(baseInvestigate);

        enemyAfterBase = baseAttack.execute(enemyHp);
        enemyAfterBuff = buffedAttack.execute(enemyHp);
        damageBase = baseDefend.calculateDamageTaken(enemyAtk);
        damageBuff = buffedDefend.calculateDamageTaken(enemyAtk);
        chanceBase = baseInvestigate.calculateFindChance();
        chanceBuff = buffedInvestigate.calculateFindChance();

        System.out.println("=== Ergebnisse ===");
        System.out.println("Enemy HP nach normalem Angriff: " + enemyAfterBase);
        System.out.println("Enemy HP nach gebufftem Angriff: " + enemyAfterBuff);
        System.out.println("Schaden ohne Def-Buff " + damageBase);
        System.out.println("Schaden mit Def-Buff " + damageBuff);
        System.out.println("Chance ohne Stealth-Buff: " + chanceBase);
        System.out.println("Chance mit Stealth-Buff: " + chanceBuff);
    }
}
