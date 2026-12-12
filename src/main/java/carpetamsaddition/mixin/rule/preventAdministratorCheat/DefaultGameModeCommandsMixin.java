/*
 * This file is part of the Carpet AMS Addition project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2023  A Minecraft Server and contributors
 *
 * Carpet AMS Addition is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Carpet AMS Addition is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Carpet AMS Addition.  If not, see <https://www.gnu.org/licenses/>.
 */

package carpetamsaddition.mixin.rule.preventAdministratorCheat;

//#if MC>=260400
//$$ import carpet.helpers.CommandSourceRequirement;
//#endif

import carpetamsaddition.helpers.rule.preventAdministratorCheat.PermissionHelper;

import net.minecraft.server.commands.DefaultGameModeCommands;
import net.minecraft.commands.CommandSourceStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Predicate;

@Mixin(DefaultGameModeCommands.class)
public abstract class DefaultGameModeCommandsMixin {
    @ModifyArg(
        method = "register",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/brigadier/builder/LiteralArgumentBuilder;requires(Ljava/util/function/Predicate;)Lcom/mojang/brigadier/builder/ArgumentBuilder;",
            remap = false
        ),
        require = 1,
        allow = 2
    )
    private static Predicate<CommandSourceStack> preventCheat(Predicate<CommandSourceStack> predicate) {
        //#if MC>=260400
        //$$ return new CommandSourceRequirement<>(source -> predicate.test(source) && PermissionHelper.canCheat(source));
        //#else
        return source -> predicate.test(source) && PermissionHelper.canCheat(source);
        //#endif
    }
}
