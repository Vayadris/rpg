package managers;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import enemies.Enemy;
import helpz.LoadSave;
import objects.Projectile;
import objects.Tower;
import scenes.Playing;
import static helpz.Constants.Towers.*;
import static helpz.Constants.Projectiles.*;

public class ProjectileManager {

	private Playing playing;
	private ArrayList<Projectile> projectiles = new ArrayList<>();
	private ArrayList<Explosion> explosions = new ArrayList<>();
	private BufferedImage[] proj_imgs, explo_imgs;
	private int proj_id = 0;
	private Tower t;

	public ProjectileManager(Playing playing) {
		this.playing = playing;
		importImgs();

	}

	private void importImgs() {
		BufferedImage atlas = LoadSave.getSpriteAtlas();
		proj_imgs = new BufferedImage[3];

		for (int i = 0; i < 3; i++)
			proj_imgs[i] = atlas.getSubimage((7 + i) * 32, 32, 32, 32);
		importExplosion(atlas);
	}

	private void importExplosion(BufferedImage atlas) {
		explo_imgs = new BufferedImage[7];

		for (int i = 0; i < 7; i++)
			explo_imgs[i] = atlas.getSubimage(i * 32, 32 * 2, 32, 32);

	}

	public void newProjectile(Tower t, Enemy e) {
		int type = getProjType(t);

		int xDist = (int) (t.getX() - e.getX());
		int yDist = (int) (t.getY() - e.getY());
		int totDist = Math.abs(xDist) + Math.abs(yDist);

		float xPer = (float) Math.abs(xDist) / totDist;

		float xSpeed = xPer * helpz.Constants.Projectiles.GetSpeed(type);
		float ySpeed = helpz.Constants.Projectiles.GetSpeed(type) - xSpeed;

		if (t.getX() > e.getX())
			xSpeed *= -1;
		if (t.getY() > e.getY())
			ySpeed *= -1;

		float rotate = 0;

		if (type == ARROW) {
			float arcValue = (float) Math.atan(yDist / (float) xDist);
			rotate = (float) Math.toDegrees(arcValue);

			if (xDist < 0)
				rotate += 180;
		}

		for(Projectile p : projectiles)
			if (!p.isActive())
				if(p.getProjectileType() == type) {
					p.reuse(t.getX() + 16, t.getY() + 16, xSpeed, ySpeed, t.getDmg(), rotate);
					return;
				}
			
		projectiles.add(new Projectile(t.getX() + 16, t.getY() + 16, xSpeed, ySpeed, t.getDmg(), rotate, proj_id++, type));

	}

	public void update() {
		for (Projectile p : projectiles)
			if (p.isActive()) {
				p.move();
				if (isProjHittingEnemy(p)) {
					p.setActive(false);
					if (p.getProjectileType() == BOMB) {
						explosions.add(new Explosion(p.getPos()));
						explodeOnEnemies(p);
					}
				} else if (isProjOutsideBounds(p)) {
					p.setActive(false);
				}
			}

		for (Explosion e : explosions)
			if (e.getIndex() < 7)
				e.update();
	}

	private void explodeOnEnemies(Projectile p) {
//		for (Enemy e : playing.getEnemyManager().getEnemies()) {
//			if (e.isAlive()) {
//				float radius = 40.0f;
//
//				float xDist = Math.abs(p.getPos().x - e.getX());
//				float yDist = Math.abs(p.getPos().y - e.getY());
//
//				float realDist = (float) Math.hypot(xDist, yDist);
//
//				if (realDist <= radius)
//					e.hurt(p.getDmg());
//			}
//
//		}
//
//	}
		 ArrayList<Enemy> damagedEnemies = new ArrayList<>(); // Track already damaged enemies

		    for (Enemy e : playing.getEnemyManager().getEnemies()) {
		        if (e.isAlive()) {
		            float radius = 40.0f; // Explosion radius

		            float xDist = Math.abs(p.getPos().x - e.getX());
		            float yDist = Math.abs(p.getPos().y - e.getY());
		            float realDist = (float) Math.hypot(xDist, yDist);

		            if (realDist <= radius && !damagedEnemies.contains(e)) {
		                e.hurt(p.getDmg());
		                damagedEnemies.add(e); // Add to the list to avoid double-damaging
		            }
		        }
		    }
		}

	private boolean isProjHittingEnemy(Projectile p) {
	    for (Enemy e : playing.getEnemyManager().getEnemies()) {
	        if (e.isAlive() && e.getBounds().contains(p.getPos())) {
	            if (p.getProjectileType() == CHAINS) {
	                // Apply slow effect only if the enemy isn't already slowed
	                if (!e.isSlowed()) {
	                    e.slow();
	                }
	            }
	            e.hurt(p.getDmg()); // Apply damage
	            return true; // Collision detected
	        }
	    }
	    return false;
	}
	
	private boolean isProjOutsideBounds(Projectile p) {
		if(p.getPos().x >= 0) 
			if(p.getPos().x <= 640) 
				if(p.getPos().y >= 0) 
					if(p.getPos().y <= 800) 
						return false;
						
		return true;
	}

	public void draw(Graphics g) {
	    Graphics2D g2d = (Graphics2D) g;
	    List<Projectile> toRemove = new ArrayList<>();

	    // Iterate through all projectiles
	    for (Projectile p : projectiles) {
	        if (!p.isActive()) {
	            toRemove.add(p); // Mark inactive projectiles for removal
	            continue; // Skip further processing
	        }

	        // Check the projectile type and draw accordingly
	        if (p.getProjectileType() == ARROW) {
	            // Apply rotation for arrow projectiles
	            g2d.translate(p.getPos().x, p.getPos().y);
	            g2d.rotate(Math.toRadians(p.getRotation()));
	            g2d.drawImage(proj_imgs[p.getProjectileType()], -16, -16, null);
	            g2d.rotate(-Math.toRadians(p.getRotation()));
	            g2d.translate(-p.getPos().x, -p.getPos().y);
	        } else {
	            // Standard drawing for non-arrow projectiles
	            g2d.drawImage(proj_imgs[p.getProjectileType()], 
	                (int) p.getPos().x - 16, 
	                (int) p.getPos().y - 16, 
	                null);
	        }
	    }

	    // Remove inactive projectiles from the list
	    projectiles.removeAll(toRemove);

	    // Draw explosions
	    drawExplosions(g2d);
	}


	private void drawExplosions(Graphics2D g2d) {
		for (Explosion e : explosions)
			if (e.getIndex() < 7)
				g2d.drawImage(explo_imgs[e.getIndex()], (int) e.getPos().x - 16, (int) e.getPos().y - 16, null);
	}

	private int getProjType(Tower t) {
		switch (t.getTowerType()) {
		case ARCHER:
			return ARROW;
		case CANNON:
			return BOMB;
		case WIZARD:
			return CHAINS;
		}
		return 0;
	}

	public class Explosion {

		private Point2D.Float pos;
		private int exploTick, exploIndex;

		public Explosion(Point2D.Float pos) {
			this.pos = pos;
		}

		public void update() {
			exploTick++;
			if (exploTick >= 6) {
				exploTick = 0;
				exploIndex++;
			}
		}

		public int getIndex() {
			return exploIndex;
		}

		public Point2D.Float getPos() {
			return pos;
		}
	}

	public void reset() {
		projectiles.clear();
		explosions.clear();
		proj_id = 0;
		
	}

}
