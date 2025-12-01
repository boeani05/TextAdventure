@FunctionalInterface
interface AttackAction {
    int execute(int enemyHp);
}

@FunctionalInterface
interface AttackModifier {
    AttackAction apply(AttackAction baseAction);
}

@FunctionalInterface
interface DefendAction {
    int calculateDamageTaken(int enemyAtk);
}

@FunctionalInterface
interface DefendModifier {
    DefendAction apply(DefendAction baseAction);
}

@FunctionalInterface
interface InvestigateAction {
    int calculateFindChance();
}

@FunctionalInterface
interface InvestigateModifier {
    InvestigateAction apply(InvestigateAction baseAction);
}
