package com.example.beachday.spawning;

import com.example.beachday.BeachDay;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import java.io.IOException;
import java.util.Locale;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.MobCategory;

/** /beachday mobs, /beachday mobs set 2, /beachday mobs on, off and reload. Needs cheats or operator. */
public final class MobCommands {
	private MobCommands() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("beachday")
				.requires(source -> source.hasPermission(2))
				.then(Commands.literal("mobs")
						.executes(context -> status(context.getSource()))
						.then(Commands.literal("set")
								.then(Commands.argument("amount", DoubleArgumentType.doubleArg(MobSettings.MIN, MobSettings.MAX))
										.executes(context -> {
											MobSettings settings = MobLimits.settings();
											settings.setAll(DoubleArgumentType.getDouble(context, "amount"));
											settings.enabled = true;
											return saveAndShow(context.getSource());
										})))
						.then(Commands.literal("on").executes(context -> {
							MobLimits.settings().enabled = true;
							return saveAndShow(context.getSource());
						}))
						.then(Commands.literal("off").executes(context -> {
							MobLimits.settings().enabled = false;
							return saveAndShow(context.getSource());
						}))
						.then(Commands.literal("reload").executes(context -> {
							try {
								MobLimits.use(MobSettings.load(BeachDay.settingsFile()));
							} catch (IOException e) {
								context.getSource().sendFailure(Component.literal(e.getMessage()));
								return 0;
							}
							return status(context.getSource());
						}))));
	}

	private static int saveAndShow(CommandSourceStack source) {
		try {
			MobLimits.settings().save(BeachDay.settingsFile());
		} catch (IOException e) {
			source.sendFailure(Component.literal("Changed for now, but couldn't save beachday.json: " + e.getMessage()));
		}
		return status(source);
	}

	private static int status(CommandSourceStack source) {
		MobSettings settings = MobLimits.settings();
		String lag = settings.lagProtection
				? String.format(Locale.ROOT, "on, using %.0f%% of the extra mobs", MobLimits.strength() * 100)
				: "off";
		String text = (settings.enabled ? "Extra mobs are on." : "Extra mobs are off.")
				+ "\nMonster limit: " + MobCategory.MONSTER.getMaxInstancesPerChunk()
				+ "\nAnimal limit: " + MobCategory.CREATURE.getMaxInstancesPerChunk()
				+ "\nBeach animals nearby: up to " + settings.beachAnimalLimit
				+ "\nLag protection: " + lag;
		source.sendSuccess(() -> Component.literal(text), false);
		return 1;
	}
}
