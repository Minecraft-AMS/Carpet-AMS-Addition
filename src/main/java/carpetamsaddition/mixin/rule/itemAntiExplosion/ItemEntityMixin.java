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

package carpetamsaddition.mixin.rule.itemAntiExplosion;

import carpetamsaddition.CarpetAMSAdditionSettings;

import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.world.damagesource.DamageSource;
//#if MC>=11904
import net.minecraft.world.damagesource.DamageTypes;
//#endif
import net.minecraft.world.entity.item.ItemEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Objects;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @ModifyVariable(
        //#if MC>12006
        method = "hurtServer",
        //#else
        //$$ method = "hurt",
        //#endif
        at = @At("HEAD"),
        argsOnly = true
    )
    private float noDamage(float damage, @Local(argsOnly = true) DamageSource source) {
        if (
            !Objects.equals(CarpetAMSAdditionSettings.itemAntiExplosion, "false") &&
            //#if MC>=11904
            source.is(DamageTypes.EXPLOSION)
            //#else
            //$$ ((DamageSourceAccessor) source).ams$IsExplosion()
            //#endif
        ) {
            return 0;
        }

        return damage;
    }
}
