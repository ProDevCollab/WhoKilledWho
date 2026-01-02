package practice.oops;

public abstract class Animal implements Swimmable, Vision {
	
	public void swim() {
		System.out.println("Most animals can swim by birth");
	};
	
	@Override
	public boolean canSeeInDark(){
		System.out.println("Animals can see in dark generally");
		return true;
	}

}
