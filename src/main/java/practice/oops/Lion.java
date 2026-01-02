package practice.oops;

public class Lion extends Animal {
	
	private String name;
	private final boolean canSwim = true;
	private final boolean nightVision = true;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isCanSwim() {
		return canSwim;
	}
	public boolean isNightVision() {
		return nightVision;
	}



	@Override
	public void swim() {		
		System.out.println(this.name + " can swim naturally");
	}
	
	@Override
	public boolean canSeeInDark() {
		System.out.println(this.getName() + " can see in dark Naturally");
		return true;
		
	}
	
	public void attack() {
		System.out.println("Lion is attacking... ");
	}

}
