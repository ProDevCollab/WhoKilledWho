package practice.oops;

import java.util.*;

public class Human implements Swimmable, Vision{ // human and childern //see, eat, swim
	//robot 
		//lion , tiger - cubs
		
		//room - we will bring 1 human and 1 lion 
		//in room - if room is dark - how human and lion can see
				// how they see when not dark
	
	private String name;
	private boolean canSwim;
	private boolean nightVision = false;
	List<Item> items = new ArrayList<>();	


	public List<Item> getItems() {
		return items;
	}

	public void setItems(List<Item> items) {
		this.items = items;
	}
	
	public void addItem(Item item) {
		items.add(item);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isCanSwim() {
		return canSwim;
	}

	public void setCanSwim(boolean canSwim) {
		this.canSwim = canSwim;
	}
	


	public boolean isNightVision() {
		return nightVision;
	}
	

	public void setNightVision(boolean nightVision) {
		this.nightVision = nightVision;
	}

	
	
	//_________________________________________________________________________________


	public void knowsToSwim(boolean learnSwim) {
		this.canSwim = learnSwim;		
	}
	
	@Override
	public void swim() {
		System.out.println(this.getName() + (this.isCanSwim() ? "knows" : "doesn't know" ) + " to Swim");
		
	}
	
	
	@Override
	public boolean canSeeInDark() {
		
		boolean hasGoggles = items.stream().anyMatch(item -> item instanceof Goggles);
		
		if(hasGoggles) {
			this.setNightVision(true);
		}
		
		if(this.isNightVision()) {			
			System.out.println(this.getName() + " is able to see in Dark");
			return true;
		}
			System.out.println(this.getName() + " can not see in Dark naturally");
			return false;
		
	}
	
	
	public void Shoot() {
		boolean hasGun = items.stream().anyMatch(item -> item instanceof ShotGun);
		
		if(this.isNightVision() && hasGun) {
			System.out.println(this.getName() + " killed the Lion, HEADSHOT!!");
		}else if(hasGun) {
			System.out.println(this.getName() + " is Shooting randomly, Killed someone else!!");
		}else {
			System.out.println(this.getName() + " is killed by Lion!!");
		}
	}
	
	

	
	
	
	

}
