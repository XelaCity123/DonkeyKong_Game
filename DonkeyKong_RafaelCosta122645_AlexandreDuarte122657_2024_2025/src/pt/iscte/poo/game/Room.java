package pt.iscte.poo.game;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import objects.Banana;
import objects.Bat;
import objects.Bomb;
import objects.Donkey;
import objects.Door;
import objects.Explode;
import objects.FireBall;
import objects.Floor;
import objects.Manel;
import objects.Meat;
import objects.Objects;
import objects.Princess;
import objects.SecretTrap;
import objects.Stairs;

import objects.Sword;
import objects.Trap;
import objects.Wall;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public class Room {
	
	private Manel manel;
	private Bomb bomb;
	private FireBall fireball;
	public List<Objects> objects = new ArrayList<>();
	public List<Donkey> kongs = new ArrayList<>();
	public int dificulty;
	public Point2D inicial;
	private int bombs;
	private int Ticks = 0;
	public List<Objects> afterExplode = new ArrayList<>();
	
	public Room() {}
	
	public static Room loadMap(String file){
			Room r = new Room();
			Scanner scanner = null;
			
			while (scanner == null) {
		        try {
		            scanner = new Scanner(new File("rooms/" + file));
		        } catch (FileNotFoundException e) {
		            System.out.println("O ficheiro " + file + " não foi encontrado. Insira outro ficheiro:");
		            Scanner s = new Scanner(System.in);
		            file = s.nextLine();
		        }
		    }
			
		try {
			int j = 0;
			while(scanner.hasNextLine()) {
				String line = scanner.nextLine();
				if(line.charAt(0) == '#') {
					continue;
				}			
				for(int i = 0; i < line.length(); i++) {
					char c = line.charAt(i);
					
					Point2D p = new Point2D(i,j);
							
					switch(c) {
						case ' ':
							r.objects.add(new Floor(p));
							break;
						case 'm':
							r.objects.add(new Floor(p));
							r.objects.add(new Meat("GoodMeat", p));
							break;
						case 'W':	
							r.objects.add(new Wall(p));
							break;
						case 'S':
							r.objects.add(new Stairs(p));
							break;
						case 't':
							r.objects.add(new Trap(p));
							break;
						case 's':
							r.objects.add(new Floor(p));
							r.objects.add(new Sword(p));
							break;
						case '0':
							r.objects.add(new Door(p));
							break;
						case 'G':
							r.objects.add(new Floor(p));
							Donkey kong = new Donkey(p, r);
							r.kongs.add(kong);
							r.objects.add(kong);
							break;
						case 'P':
							r.objects.add(new Floor(p));
							r.objects.add(new Princess(p));
							break;
						case 'H':
							r.objects.add(new Floor(p));
							r.inicial = p;
							break;
						case 'b':
							r.objects.add(new Floor(p));
							r.objects.add(new Bat(p, r));
							break;
						case 'T':
							r.objects.add(new SecretTrap("Wall", p));
							break;
						case 'B':
							r.objects.add(new Floor(p));
							r.objects.add(new Bomb(p, false));
							break;
						default:
					}
				}
				j++;
			}      
		 } catch (Exception e) {
		        System.err.println("Erro no ficheiro " + file + ": " + e.getMessage());
		        ImageGUI.getInstance().dispose();
		        System.exit(1);
		    } finally {
		        if (scanner != null) {
		            scanner.close();
		        }
		    }		
		return r;
	}
		
	public Manel getManel() {
		return this.manel;
	}
	
	public void setManel(Manel m) {
		this.manel = m;
	}
	
	public Bomb getBomb() {
		for(Objects o : objects)
			if(o instanceof Bomb) {
				Bomb b = (Bomb) o;
				return b;
			}
		return null;
	}
	
	public void setBomb(Bomb b) {
		this.bomb = b;
	}
	
	public int getBombs() {
		return bombs;
	}
	
	public Door getDoor() {
		for(Objects o : objects)
			if(o instanceof Door) {
				Door d = (Door) o;
				return d;
			}
		return null;
	}
	
	public void setDificulty(int d) {
		this.dificulty = d;
	}
	
	public Princess getPrincess() {
		for(Objects o : objects)
			if(o instanceof Princess) {
				Princess p = (Princess) o;
				return p;
			}
		return null;
	
	}
	
	public void setTicks(int i) {
		this.Ticks = i;
	}
	
	public void moveManel() {
		this.manel.move();	
	}
	
	public void moveDonky() {
		for(Donkey d : kongs) {
			d.move();
		}
	}
	
	public void moveBat() {
		for(Objects o : objects) {
			if(o instanceof Bat) {
				Bat b = (Bat) o;
				b.move();
			}
		}
	}
	
	public void lancaBanana(int dif) {
		Random ra = new Random();
        int n = ra.nextInt(100) + 1;    	
			for(Donkey d : kongs)
				if(n <= dif * 16) {
					 Banana b = new Banana(d.getPosition(), this);
					 d.bananas.add(b);
					 objects.add(b);
				}
			ImageGUI.getInstance().update();
	}
	
	public void setFireBall(FireBall f) {
		this.fireball = f;
	}
	
	public void moveFire() {
		List<Objects> tempr = new ArrayList<>();
		if(!(this.fireball == null)) {
			for(Objects o : objects) 
				if(o instanceof FireBall) {
					FireBall f = (FireBall) o;
					f.move();
					for(Donkey d : kongs)
						if(f.getPosition().equals(d.getPosition())) {
							d.setLife(d.getLife()-f.getDemage());
							ImageGUI.getInstance().setStatusMessage("O Donkey foi atingido por fogo e ficou com: " + d.getLife() + " pontos de vida");
							if(d.getLife() <= 0) {
								ImageGUI.getInstance().setStatusMessage("O Donkey foi morto pelo fogo");
								tempr.add(d);
								ImageGUI.getInstance().removeImage(d);
							}
						}
				}
		}else {
			
		}
		objects.removeAll(tempr);
		kongs.removeAll(tempr);
	}
	
	public void falling() {
		manel.fall();
		for(Objects o : objects) {
			if(o instanceof Banana) {
				Banana b = (Banana) o;
				b.move();			
			}
		}
	}
	
	public void printingMensege() {
		
		List<Objects> temp = new ArrayList<>();
		
		for(Objects o : objects) {
			if(o instanceof Sword) {
				Sword s = (Sword) o;
				if(this.manel.getPosition().equals(s.getPosition())) {
					this.manel.setDamage(this.manel.getDamage()+s.getDamage());
					ImageGUI.getInstance().setStatusMessage("O Dano Aumentou Para 15 Pontos E Agora É De 25");
					temp.add(s);
					ImageGUI.getInstance().removeImage(s);
				}
			}
			
			if(o instanceof Donkey) {
				Donkey d = (Donkey) o;
				if(d.life < 1) {
					temp.add(d);
					ImageGUI.getInstance().removeImage(d);
					ImageGUI.getInstance().setStatusMessage("O Donkey foi morto");
				}
			}
			
			if(o instanceof Meat) {
				Meat m = (Meat) o;
				if(this.manel.getPosition().equals(m.getPosition())) {
					this.manel.setLife(this.manel.getLife() + m.getHeal());
					if(this.manel.getLife() > 100) {
						this.manel.setLife(100); 
					}
					if(m.isState()) {
						ImageGUI.getInstance().setStatusMessage("O jumpMan ganhou vida, agora tem: " + this.manel.getLife());	
					}else {
						ImageGUI.getInstance().setStatusMessage("A carne estragou, o jumpMan perdeu vida, agora tem: " + this.manel.getLife());	
					}
					temp.add(m);
					ImageGUI.getInstance().removeImage(m);
				}
			}
			
			if(o instanceof Bomb) {
				Bomb b = (Bomb) o;
				if(this.manel.getPosition().equals(b.getPosition())) {
					bombs++;
					b.setApanha(true);
					temp.add(b);
					ImageGUI.getInstance().removeImage(b);
					ImageGUI.getInstance().setStatusMessage("Apanhaste a bomba, carrega na tecla 'b' para a largar");	
				}
			}
			
								
			if(o instanceof Princess) {
				Princess p = (Princess) o;
				if(this.manel.getPosition().equals(p.getPosition())) {
					ImageGUI.getInstance().showMessage("Vitoria","Salvas-te a Princesa");					
				}
			}
		}
		kongs.removeAll(temp);
		objects.removeAll(temp);
	}
	
	public void DamageD() {
		
		for(Objects o : objects)
			if(o instanceof Donkey) {
				Donkey d = (Donkey) o;
				if(d.nextPosition().equals(this.manel.getPosition()) || d.getPosition().equals(manel.getPosition())) {
					this.manel.setLife(this.manel.getLife() - d.getDamage());
					ImageGUI.getInstance().setStatusMessage("Jump Man foi atacado: life: " + this.manel.getLife() + "/100");
				}
			}
	}
	
	public void DamageT() {
		
		List<Objects> tempr = new ArrayList<>();
		List<Objects> tempa = new ArrayList<>();
		
		for(Objects o : objects) {
			if(o instanceof Trap) {
				Trap t = (Trap) o;
				if(t.getPosition().equals(this.manel.getPosition().plus(new Vector2D(0,1)))){
					this.manel.setLife(this.manel.getLife() - t.getDamage());;
					ImageGUI.getInstance().setStatusMessage("Jump Man foi atacado por uma trap: life: " + this.manel.getLife() + "/100");
				}
			}
			
			if(o instanceof SecretTrap) {
				SecretTrap st = (SecretTrap) o;
				if(st.getPosition().equals(this.manel.getPosition().plus(new Vector2D(0,1)))) {
					tempr.add(st);
					SecretTrap s = new SecretTrap("Trap", st.getPosition());
					tempa.add(s);
					this.manel.setLife(this.manel.getLife() - st.getDamage());
					ImageGUI.getInstance().setStatusMessage("Jump Man foi atacado por uma trap secreta: life: " + this.manel.getLife() + "/100");
				}
			}
		}
		objects.removeAll(tempr);
		objects.addAll(tempa);
	}
	
	public void DamageBat() {
		
		List<Objects> temp = new ArrayList<>();
		for(Objects o : objects) {
			if(o instanceof Bat) {
				Bat b = (Bat) o;
				if(b.nextPosition().equals(this.manel.getPosition()) || b.getPosition().equals(this.manel.getPosition())) {
					this.manel.setLife(this.manel.getLife() - b.getDamage());
					ImageGUI.getInstance().setStatusMessage("O morcego atacou o JumpMan e agora ele tem: " + this.manel.getLife());
					temp.add(b);
					ImageGUI.getInstance().removeImage(b);
				}
			}
		}
		objects.removeAll(temp);
	}
		
	public void DamageM() {
		
		List<Objects> temp = new ArrayList<>();
		for(Objects o : objects) {
			if(o instanceof Donkey) {
				Donkey d = (Donkey) o;
				if(this.manel.nextPosition().equals(d.getPosition())) {
					d.setLife(d.getLife() - this.manel.getDamage());
					ImageGUI.getInstance().setStatusMessage("O Donkey Foi Atacado: life: " + d.getLife() + "/100");
				}
			}
			if(o instanceof Bat) {
				Bat b = (Bat) o;
				if(this.manel.nextPosition().equals(b.getPosition())) {
					this.manel.setLife(this.manel.getLife() - b.getDamage());
					ImageGUI.getInstance().setStatusMessage("O morcego atacou o JumpMan e agora ele tem: " + this.manel.getLife());
					temp.add(b);
					ImageGUI.getInstance().removeImage(b);
				}
			}
		}
		objects.removeAll(temp);
	}
	
	public void DamageBana() {
		for(Objects o : objects) {
			if(o instanceof Banana) {
				Banana b = (Banana) o;
				if(this.manel.getPosition().equals(b.getPosition())) {
					this.manel.setLife(this.manel.getLife() - b.getDamage());
					ImageGUI.getInstance().setStatusMessage("O JumpMan levou com uma banana: life: " + this.manel.getLife() + "/100");
				}
			}
		}
	}
	
	public void changeMeat() {
		
		List<Objects> tempr = new ArrayList<>();
		List<Objects> tempa = new ArrayList<>();
		
		for(Objects o : objects) {
			if(o instanceof Meat) {
				Meat m = (Meat) o;
				if(m.state) {
					Meat m1 = new Meat("BadMeat", m.getPosition());
					m1.setHeal(-20);
					m1.state = false;
					tempa.add(m1);
					tempr.add(m);
				}
			}
		}
		objects.removeAll(tempr);
		objects.addAll(tempa);
	}
	
	public void explode() {
		
		List<Objects> temp = new ArrayList<>();
		List<Objects> tempa = new ArrayList<>();
		Point2D p = null;
		bombs--;
		if(this.bomb == null) {
			p = manel.getPosition();
		}else {
			p = this.bomb.getPosition();
		}
			for(Objects o : objects) {
				Point2D po = o.getPosition();
				Explode e = new Explode(po);
				if (Math.abs(po.getX() - p.getX()) <= 1 && Math.abs(po.getY() - p.getY()) <= 1) {
					tempa.add(e);
					afterExplode.add(e);
					if (o instanceof Wall || o instanceof Floor || o instanceof Door || o instanceof Stairs) {
		               continue;
		            }
					temp.add(o);			
		           }
			}
			kongs.removeAll(temp);
			objects.removeAll(temp);
			objects.addAll(tempa);
			if (Math.abs(manel.getPosition().getX() - p.getX()) <= 1 && Math.abs(manel.getPosition().getY() - p.getY()) <= 1) {
				manel.setLife(-1);
			}
	}
		
}