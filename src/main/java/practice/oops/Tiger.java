package practice.oops;

public class Tiger extends Animal {
	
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



	@Override
	public void swim() {
		System.out.println(this.getName() + " can swim naturally");
	}
//	@Override
//	public void see() {
//		System.out.println(this.getName() + " can see in dark Naturally");
//		
//	}

}
