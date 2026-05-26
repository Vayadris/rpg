package managers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import events.Wave;
import scenes.Playing;
import ui.ActionBar;

public class WaveManager {

	private Playing playing;
	private ArrayList<Wave> waves = new ArrayList<>();
	private int enemySpawnTickLimit = 60*1; // 1 seconds
	private int enemySpawnTick = enemySpawnTickLimit;
	private int enemyIndex, waveIndex;
	private int waveTickLimit = 60 * 5;
	private int waveTick = 0;
	private boolean waveStartTimer,waveTickTimerOver;
	private ActionBar actionBar;

	public WaveManager(Playing playing, ActionBar actionBar) {
		this.playing = playing;
		this.actionBar = actionBar;
		
		createWaves(10);
	}

	public void update() {
		if (enemySpawnTick < enemySpawnTickLimit)
			enemySpawnTick++;
		
		if(waveStartTimer) {
			waveTick++;
			if (waveTick >= waveTickLimit) {
                waveTickTimerOver = true;
            }
		}
	}
	public void increaseWaveIndex() {
		waveIndex++;
		waveTick = 0;
		waveTickTimerOver = false;
		waveStartTimer = false;
	}
	
	public boolean isWaveTimerOver() {
		
		return waveTickTimerOver;
	}
	
	public void startWaveTimer() {
		waveStartTimer = true;
	}

	public int getNextEnemy() {
		enemySpawnTick = 0;
		return waves.get(waveIndex).getEnemyList().get(enemyIndex++);
	}

	private void createWaves(int numberOfWaves) {
	    Random random = new Random();

	    // Create the specified number of waves
	    for (int waveNum = 0; waveNum < numberOfWaves; waveNum++) {
	        ArrayList<Integer> enemyList = new ArrayList<>();

	        // Number of enemies increases as waves progress
	        int numberOfEnemies = 10 + waveNum * 2;

	        // Populate the enemy list for this wave
	        for (int i = 0; i < numberOfEnemies; i++) {
	            int enemyType;
	            if (waveNum < 3) {
	                // Early waves: Types 0 or 1
	                enemyType = random.nextInt(2);
	            } else if (waveNum < 6) {
	                // Medium waves: Types 0, 1, or 2
	                enemyType = random.nextInt(3);
	            } else {
	                // Later waves: Types 0, 1, 2, or 3
	                enemyType = random.nextInt(4);
	            }
	            enemyList.add(enemyType);
	        }

	        // Add this wave to the list of waves
	        waves.add(new Wave(enemyList));
	    }
	}
	
	public ArrayList<Wave> getWaves() {
		return waves;
	}

	public boolean isTimeForNewEnemy() {
		return enemySpawnTick >= enemySpawnTickLimit;
	}

	public boolean isThereMoreEnemiesInWave() {
		return enemyIndex < waves.get(waveIndex).getEnemyList().size();
	}

	public boolean isThereMoreWaves() {
		return waveIndex +1 < waves.size();
		
	}
	public int getWaveGoldReward() {
	    actionBar.addGold(15); // Update gold in ActionBar
	    return actionBar.getGold(); // Return the updated gold
	}

	public void resetEnemyIndex() {
		enemyIndex = 0;
		
	}
	public int getWaveIndex() {
		return waveIndex;
	}
	public float getTimeLeft() {
		float ticksLeft = waveTickLimit - waveTick;
		return ticksLeft / 60.0f;
	}

	public boolean isWaveTimerStarted() {
		return waveStartTimer;
	}

	public void reset() {
		waves.clear();
		createWaves(10);
		enemyIndex = 0;
		waveIndex = 0;
		waveStartTimer = false;
		waveTickTimerOver = false;
		enemySpawnTick = enemySpawnTickLimit;
		
	}
}
