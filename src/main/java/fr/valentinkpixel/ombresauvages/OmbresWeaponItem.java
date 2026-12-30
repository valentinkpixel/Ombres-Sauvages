package fr.valentinkpixel.ombresauvages;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Arme de mêlée d'Ombres Sauvages : applique un effet thématique à la cible.
 * Les valeurs sont volontairement courtes pour conserver un combat équilibré.
 */
public final class OmbresWeaponItem extends Item {
    public enum Power {
        NONE, WITHER, MIST, ASH, EXECUTIONER, EARTH, ANCIENT, VOID, GUARDIAN
    }

    private final Power power;

    public OmbresWeaponItem(Properties properties, Power power) {
        super(properties);
        this.power = power;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        switch (power) {
            case WITHER -> target.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, 0), attacker);
            case MIST -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 0), attacker);
            case ASH -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0), attacker);
            case EXECUTIONER -> target.addEffect(new MobEffectInstance(MobEffects.WITHER, 30, 0), attacker);
            case EARTH -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, 1), attacker);
            case ANCIENT -> target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0), attacker);
            case VOID -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 50, 0), attacker);
            case GUARDIAN -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 35, 0), attacker);
            case NONE -> { }
        }
        return super.hurtEnemy(stack, target, attacker);
    }
}
