package javaTEST;

public interface Living {
	public String getName();
	public int getAtk();
	public int getDef();
	public int getHP();
	public void setHP(int newHP);
	public boolean attack(Living l);
}
