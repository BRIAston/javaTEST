package javaTEST;

public class Warrior extends Human{
	public Warrior(String s) {
		super(s, 5, 2, 20);
	}
	@Override
	public boolean attack(Living l) {
		int temp = this.getAtk() - l.getDef();
		if (temp < 0) {
			return false;
		}else {
			l.setHP(l.getHP()-temp);
			return true;
		}
	}

}
