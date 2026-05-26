package helpz;

public class Constants {

	public static class Projectiles {
		public static final int ARROW = 0;
		public static final int CHAINS = 1;
		public static final int BOMB = 2;

		public static float GetSpeed(int type) {
			switch (type) {
			case ARROW:
				return 14f;
			case BOMB:
				return 6f;
			case CHAINS:
				return 8f;
			}
			return 0f;
		}
	}

	public static class Towers {
		public static final int CANNON = 0;
		public static final int ARCHER = 1;
		public static final int WIZARD = 2;
		
		public static int GetTowerCost(int towerType) {
			switch (towerType) {
            case CANNON:
                return 65;
            case ARCHER:
                return 30;
            case WIZARD:
                return 45;
            }
            return 0;
		}

		public static String GetName(int towerType) {
			switch (towerType) {
			case CANNON:
				return "Cannon";
			case ARCHER:
				return "Archer";
			case WIZARD:
				return "Wizard";
			}
			return "";
		}

		public static int GetStartDmg(int towerType) {
			switch (towerType) {
			case CANNON:
				return 15;
			case ARCHER:
				return 2;
			case WIZARD:
				return 1;
			}

			return 0;
		}

		public static float GetDefaultRange(int towerType) {
			switch (towerType) {
			case CANNON:
				return 70;
			case ARCHER:
				return 125;
			case WIZARD:
				return 90;
			}

			return 0;
		}

		public static float GetDefaultCooldown(int towerType) {
			switch (towerType) {
			case CANNON:
				return 105;
			case ARCHER:
				return 24;
			case WIZARD:
				return 60;
			}

			return 0;
		}
	}

	public static class Direction {
		public static final int LEFT = 0;
		public static final int UP = 1;
		public static final int RIGHT = 2;
		public static final int DOWN = 3;
	}

	public static class Enemies {

		public static final int ORC = 0;
		public static final int BAT = 1;
		public static final int KNIGHT = 2;
		public static final int WOLF = 3;
		
		
		public static int GetLiveWorth(int enemyType) {
			switch (enemyType) {
            case ORC:
                return 2;
            case BAT:
                return 1;
            case KNIGHT:
                return 5;
            case WOLF:
                return 3;
            }
            return 0;
		}
		public static int GetReward(int enemyType) {
			switch (enemyType) {
            case ORC:
                return 3;
            case BAT:
                return 2;
            case KNIGHT:
                return 8;
            case WOLF:
                return 4;
            }
            return 0;
		}

		public static float GetSpeed(int enemyType) {
			switch (enemyType) {
			case ORC:
				return 0.80f;
			case BAT:
				return 1.25f;
			case KNIGHT:
				return 0.65f;
			case WOLF:
				return 1.45f;
			}
			return 0;
		}

		public static int GetStartHealth(int enemyType) {
			switch (enemyType) {
			case ORC:
				return 205;
			case BAT:
				return 105;
			case KNIGHT:
				return 405;
			case WOLF:
				return 195;
			}
			return 0;
		}
	}

	public static class Tiles {
		public static final int WATER_TILE = 0;
		public static final int GRASS_TILE = 1;
		public static final int ROAD_TILE = 2;
	}

}
