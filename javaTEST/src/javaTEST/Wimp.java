package javaTEST;

public class Wimp extends Human{
	public Wimp(String s) {
		super(s, 1, 1, 10);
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
