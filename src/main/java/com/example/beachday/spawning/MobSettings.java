package com.example.beachday.spawning;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * The numbers in config/beachday.json. 1.0 is normal Minecraft, 2.0 is twice as many.
 * Edit the file and run "/beachday mobs reload", or use "/beachday mobs set 2".
 */
public class MobSettings {
	public static final double MIN = 1.0;
	public static final double MAX = 4.0;
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	public boolean enabled = true;
	public double monsters = 1.5;
	public double animals = 1.75;
	public double bats = 1.25;
	public double axolotls = 1.5;
	public double glowSquid = 1.5;
	public double squidAndDolphins = 1.75;
	public double fish = 1.5;

	/** Beach animals don't use up the normal animal limit. This is how many can be within 64 blocks. */
	public int beachAnimalLimit = 18;
	/** Makes groups bigger on newly created beaches. Needs a restart. */
	public double beachGroupSize = 1.5;

	/** Goes back toward normal limits while the game is struggling. */
	public boolean lagProtection = true;

	public void setAll(double value) {
		this.monsters = this.animals = this.bats = this.axolotls = value;
		this.glowSquid = this.squidAndDolphins = this.fish = value;
		this.clamp();
	}

	/** The names are the ones Minecraft uses for its mob categories. */
	public double multiplierFor(String category) {
		return switch (category) {
			case "monster" -> this.monsters;
			case "creature" -> this.animals;
			case "ambient" -> this.bats;
			case "axolotls" -> this.axolotls;
			case "underground_water_creature" -> this.glowSquid;
			case "water_creature" -> this.squidAndDolphins;
			case "water_ambient" -> this.fish;
			default -> 1.0;
		};
	}

	/** Keeps a typo like 100 from freezing the game. */
	private void clamp() {
		this.monsters = clamp(this.monsters, MIN, MAX);
		this.animals = clamp(this.animals, MIN, MAX);
		this.bats = clamp(this.bats, MIN, MAX);
		this.axolotls = clamp(this.axolotls, MIN, MAX);
		this.glowSquid = clamp(this.glowSquid, MIN, MAX);
		this.squidAndDolphins = clamp(this.squidAndDolphins, MIN, MAX);
		this.fish = clamp(this.fish, MIN, MAX);
		this.beachAnimalLimit = (int) clamp(this.beachAnimalLimit, 0, 60);
		this.beachGroupSize = clamp(this.beachGroupSize, 1.0, 3.0);
	}

	private static double clamp(double value, double min, double max) {
		return Double.isNaN(value) ? min : Math.max(min, Math.min(max, value));
	}

	/** Reads the file, or creates it the first time. Throws if the file has a mistake in it. */
	public static MobSettings load(Path file) throws IOException {
		if (Files.notExists(file)) {
			MobSettings defaults = new MobSettings();
			defaults.save(file);
			return defaults;
		}
		try (Reader reader = Files.newBufferedReader(file)) {
			MobSettings settings = GSON.fromJson(reader, MobSettings.class);
			if (settings == null) {
				settings = new MobSettings();
			}
			settings.clamp();
			return settings;
		} catch (JsonParseException | NumberFormatException e) {
			throw new IOException("beachday.json has a mistake in it: " + e.getMessage(), e);
		}
	}

	public void save(Path file) throws IOException {
		Files.createDirectories(file.getParent());
		try (Writer writer = Files.newBufferedWriter(file)) {
			GSON.toJson(this, writer);
		}
	}
}
