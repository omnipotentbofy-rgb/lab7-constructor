import java.util.Random;

public class Character {

    // Private fields
    private String name;
    private int hp;
    private int maxHp;
    private int mp;
    private int maxMp;
    private int gold;

    // ─────── 🟢 Core (60 оноо) ───────

    // Constructor 1 — default constructor with chaining
    public Character(String name) {
        this(name, 100, 50);
    }

    // Constructor 2 — custom stats constructor
    public Character(String name, int hp, int mp) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.mp = mp;
        this.maxMp = mp;
        this.gold = 0;
    }

    // Constructor 3 — copy constructor
    public Character(Character other) {
        this.name = other.name;
        this.hp = other.hp;
        this.maxHp = other.maxHp;
        this.mp = other.mp;
        this.maxMp = other.maxMp;
        this.gold = other.gold;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMp() {
        return mp;
    }

    public int getMaxMp() {
        return maxMp;
    }

    public int getGold() {
        return gold;
    }

    // ─────── 🟡 Stretch (30 оноо) ───────

    public static Character createWarrior(String name) {
        return new Character(name, 150, 20);
    }

    public static Character createMage(String name) {
        return new Character(name, 80, 120);
    }

    public static Character random(String name) {
        Random rand = new Random();
        int hp = 50 + rand.nextInt(101);  // 50..150
        int mp = 20 + rand.nextInt(81);   // 20..100
        return new Character(name, hp, mp);
    }
}

// ─────── 🔴 Bonus (10 оноо) ───────

class CharacterBuilder {
    private String name = "Hero";
    private int hp = 100;
    private int mp = 50;
    private int gold = 0;

    public CharacterBuilder name(String name) {
        this.name = name;
        return this;
    }

    public CharacterBuilder hp(int hp) {
        this.hp = hp;
        return this;
    }

    public CharacterBuilder mp(int mp) {
        this.mp = mp;
        return this;
    }

    public CharacterBuilder gold(int gold) {
        this.gold = gold;
        return this;
    }

    public Character build() {
        Character character = new Character(name, hp, mp);
        // Set the gold field using reflection since it's private
        try {
            java.lang.reflect.Field goldField = Character.class.getDeclaredField("gold");
            goldField.setAccessible(true);
            goldField.set(character, gold);
        } catch (Exception e) {
            // If reflection fails, gold will be 0 (default)
        }
        return character;
    }
}

