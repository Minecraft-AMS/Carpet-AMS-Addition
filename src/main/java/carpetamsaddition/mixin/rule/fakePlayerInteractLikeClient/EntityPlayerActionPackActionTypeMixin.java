/*
 * This file is part of the Carpet AMS Addition project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2026 A Minecraft Server and contributors
 *
 * Carpet AMS Addition is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Carpet AMS Addition is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Carpet AMS Addition. If not, see <https://www.gnu.org/licenses/>.
 */

package carpetamsaddition.mixin.rule.fakePlayerInteractLikeClient;

import carpetamsaddition.CarpetAMSAdditionSettings;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
//#if MC>=12100
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
//#endif
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "carpet.helpers.EntityPlayerActionPack$ActionType$1")
public abstract class EntityPlayerActionPackActionTypeMixin {
    //#if MC<260400
    @WrapOperation(
        method = "execute(Lnet/minecraft/server/level/ServerPlayer;Lcarpet/helpers/EntityPlayerActionPack$Action;)Z",
        at = @At(
            value = "INVOKE",
            //#if MC>=260000
            //$$ target = "Lnet/minecraft/world/entity/Entity;interact(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/InteractionResult;"
            //#else
            target = "Lnet/minecraft/world/entity/Entity;interactAt(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"
            //#endif
        )
    )
    private InteractionResult onInteractAt(
        Entity entity, Player player,
        //#if MC>=260000
        //$$ InteractionHand hand, Vec3 hitPos,
        //#else
        Vec3 hitPos, InteractionHand hand,
        //#endif
        Operation<InteractionResult> original
    ) {
        InteractionResult originalResult = original.call(
            entity, player,
            //#if MC>=260000
            //$$ hand, hitPos
            //#else
            hitPos, hand
            //#endif
        );

        if (CarpetAMSAdditionSettings.fakePlayerInteractLikeClient) {
            if (entity instanceof ArmorStand) {
                ArmorStand stand = (ArmorStand) entity;
                ItemStack handItem = player.getItemInHand(hand);
                if (!stand.isMarker() && handItem.getItem() != Items.NAME_TAG && !player.isSpectator()) {
                    return InteractionResult.PASS;
                }
            }
        }

        return originalResult;
    }
    //#endif

    //#if MC>=12100
    @WrapOperation(
        method = "execute(Lnet/minecraft/server/level/ServerPlayer;Lcarpet/helpers/EntityPlayerActionPack$Action;)Z",
        at = @At(
            value = "INVOKE",
            //#if MC>=260000
            //$$ target = "Lnet/minecraft/server/level/ServerPlayer;interactOn(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/InteractionResult;"
            //#else
            target = "Lnet/minecraft/server/level/ServerPlayer;interactOn(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"
            //#endif
        )
    )
    private InteractionResult onInteractOn(
        ServerPlayer player, Entity entity,
        //#if MC>=260000
        //$$ InteractionHand hand, Vec3 hitPos,
        //#else
        InteractionHand hand,
        //#endif
        Operation<InteractionResult> original
    ) {
        //#if MC>=260400
        //$$ if (CarpetAMSAdditionSettings.fakePlayerInteractLikeClient && entity instanceof ArmorStand && !((ArmorStand) entity).isMarker() && player.getItemInHand(hand).getItem() != Items.NAME_TAG && !player.isSpectator()) {
        //$$     return InteractionResult.PASS;
        //$$ }
        //#endif

        InteractionResult originalResult = original.call(
            player, entity,
            //#if MC>=260000
            //$$ hand, hitPos
            //#else
            hand
            //#endif
        );

        if (CarpetAMSAdditionSettings.fakePlayerInteractLikeClient) {
            if (entity instanceof AbstractBoat) {
                if (!player.isSecondaryUseActive()) {
                    return InteractionResult.SUCCESS;
                }
            } else if (entity instanceof AbstractMinecart) {
                AbstractMinecart minecart = (AbstractMinecart) entity;
                if (!player.isSecondaryUseActive() && !minecart.isVehicle()) {
                    return InteractionResult.SUCCESS;
                }
            }
        }

        return originalResult;
    }
    //#endif
}
