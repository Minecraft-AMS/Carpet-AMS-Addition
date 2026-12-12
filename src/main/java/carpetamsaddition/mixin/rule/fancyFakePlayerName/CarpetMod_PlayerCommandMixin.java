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

package carpetamsaddition.mixin.rule.fancyFakePlayerName;

import carpet.commands.PlayerCommand;

import carpetamsaddition.CarpetAMSAdditionSettings;
import carpetamsaddition.helpers.rule.fancyFakePlayerName.FancyNameHelper;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.brigadier.context.CommandContext;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Objects;

@Mixin(PlayerCommand.class)
public abstract class CarpetMod_PlayerCommandMixin {
    @WrapOperation(
        method = "spawn",
        at = @At(
            value = "INVOKE",
            //#if MC>=260400
            //$$ target = "Lnet/minecraft/commands/arguments/StringArgument;getString(Lcom/mojang/brigadier/context/CommandContext;Ljava/lang/String;)Ljava/lang/String;"
            //#else
            target = "Lcom/mojang/brigadier/arguments/StringArgumentType;getString(Lcom/mojang/brigadier/context/CommandContext;Ljava/lang/String;)Ljava/lang/String;"
            //#endif
        ),
        remap = false
    )
    private static String spawn(CommandContext<?> context, String name, Operation<String> original) {
       return
           !Objects.equals(CarpetAMSAdditionSettings.fancyFakePlayerName, "false") ?
           FancyNameHelper.addBotNameSuffix(context, name, CarpetAMSAdditionSettings.fancyFakePlayerName) :
           original.call(context, name);
    }

    @WrapOperation(
        method = "cantSpawn",
        at = @At(
            value = "INVOKE",
            //#if MC>=260400
            //$$ target = "Lnet/minecraft/commands/arguments/StringArgument;getString(Lcom/mojang/brigadier/context/CommandContext;Ljava/lang/String;)Ljava/lang/String;"
            //#else
            target = "Lcom/mojang/brigadier/arguments/StringArgumentType;getString(Lcom/mojang/brigadier/context/CommandContext;Ljava/lang/String;)Ljava/lang/String;"
            //#endif
        ),
        require = 1,
        remap = false
    )
    private static String cantSpawn(CommandContext<?> context, String name, Operation<String> original) {
        return
            !Objects.equals(CarpetAMSAdditionSettings.fancyFakePlayerName, "false") ?
            FancyNameHelper.addBotNameSuffix(context, name, CarpetAMSAdditionSettings.fancyFakePlayerName) :
            original.call(context, name);
    }
}
