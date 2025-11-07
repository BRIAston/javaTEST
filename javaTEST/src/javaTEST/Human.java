package javaTEST;

public abstract class Human implements Living {
	private String name;
	private int atk;
	private int def;
	private int HP;
	
	public Human(String s, int a, int d, int h) {
		name = s;
		atk = a;
		def = d;
		HP = h;
	}
	public String getName() {
		return name;
	}
	public int getAtk() {
		return atk;
	}
	public int getDef() {
		return def;
	}
	public int getHP() {
		return HP;
	}
	public void setHP(int newHP) {
		HP = newHP;
	}
	public abstract boolean attack(Living l);
}
