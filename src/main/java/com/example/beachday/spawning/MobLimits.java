package com.example.beachday.spawning;

/** Works out the mob limits. No Minecraft code in here, which makes it easy to test. */
public final class MobLimits {
	/** Average milliseconds per tick. Above 50 the game runs in slow motion. */
	private static final double BUSY_MS = 40.0;
	private static final double RELAXED_MS = 30.0;
	private static final double STEP = 0.25;

	private static volatile MobSettings settings = new MobSettings();
	/** 1 = all the extra mobs, 0 = normal Minecraft. */
	private static volatile double strength = 1.0;

	private MobLimits() {
	}

	public static MobSettings settings() {
		return settings;
	}

	public static double strength() {
		return strength;
	}

	public static void use(MobSettings newSettings) {
		settings = newSettings;
		strength = 1.0;
	}

	/** Turns Minecraft's own limit into ours. */
	public static int limitFor(String category, int normalLimit) {
		MobSettings now = settings;
		if (!now.enabled || normalLimit <= 0) {
			return normalLimit;
		}
		double extra = (now.multiplierFor(category) - 1.0) * strength;
		return (int) Math.round(normalLimit * (1.0 + extra));
	}

	/** Called every few seconds. Eases off when the game is slow and builds back up when it recovers. */
	public static void updateForLag(double averageTickMs) {
		if (!settings.lagProtection) {
			strength = 1.0;
		} else if (averageTickMs > BUSY_MS) {
			strength = Math.max(0.0, strength - STEP);
		} else if (averageTickMs < RELAXED_MS) {
			strength = Math.min(1.0, strength + STEP);
		}
	}
}
