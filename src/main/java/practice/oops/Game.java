package practice.oops;

import java.util.*;

public class Game {

	public static void main(String[] args) {
		
		//1st human 
		//2nd human 
		
		//1 googles - in the room (lying in the corner behind the lion)
		
		//1 lion (mother lion needs to protect the cub from human)
		//1 lion cub
		
		Room r1 = new Room();
		r1.setDark(false);
		
		Human dileep = new Human(); 
		dileep.setName("Dileep");
		Human akshita = new Human(); 
		akshita.setName("Akshita");
		
		
		dileep.addItem(new Goggles());
		akshita.addItem(new ShotGun());
		
		Lion king = new Lion();
		Lion simba = new LionCub();
		
		
		king.attack();
		if(r1.checkVisiblity(dileep)) {
			dileep.Shoot();
		}
		
		if(r1.checkVisiblity(akshita)) {
			akshita.Shoot();
		}
		

	}

}
