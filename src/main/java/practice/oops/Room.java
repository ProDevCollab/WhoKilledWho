package practice.oops;

public class Room {
	
	private boolean isDark;
	
	public boolean isDark() {
		return isDark;
	}
	public void setDark(boolean isDark) {
		this.isDark = isDark;
	}

	//____________________________________________

	Human h1 = new Human();
	
	public void session() {
		
		h1.knowsToSwim(true); //h1.canSwim = true;
		
		
	}
	
	public boolean checkVisiblity(Vision v) {
		if(isDark &&  v.canSeeInDark()==false) {
			return false;
		}
		return true;
	}
	
}
