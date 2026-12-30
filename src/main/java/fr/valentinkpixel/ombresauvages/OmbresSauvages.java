package fr.valentinkpixel.ombresauvages;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(OmbresSauvages.MOD_ID)
public final class OmbresSauvages {
    public static final String MOD_ID = "ombres_sauvages";
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    // Reliques et composants de fabrication pour donner une progression au mod.
    public static final RegistryObject<Item> FRAGMENT_AME = material("fragment_ame");
    public static final RegistryObject<Item> COEUR_CENDRES = material("coeur_cendres");
    public static final RegistryObject<Item> ECORCE_ANCIENNE = material("ecorce_ancienne");
    public static final RegistryObject<Item> ESSENCE_BRUME = material("essence_brume");
    public static final RegistryObject<Item> ECLAT_NEANT = material("eclat_neant");

    // Armes de mêlée aux statistiques et effets dédiés ; arc et arbalète
    // conservent les mécaniques natives de Minecraft.
    public static final RegistryObject<Item> EPEE_DES_DAMNES = meleeWeapon("epee_des_damnes", 900, 7.0, -2.5, OmbresWeaponItem.Power.WITHER);
    public static final RegistryObject<Item> LAME_DES_BRUMES = meleeWeapon("lame_des_brumes", 720, 6.0, -2.1, OmbresWeaponItem.Power.MIST);
    public static final RegistryObject<Item> ESPADON_ROI_CENDRES = meleeWeapon("espadon_roi_des_cendres", 1200, 9.0, -3.1, OmbresWeaponItem.Power.ASH);
    public static final RegistryObject<Item> HACHE_DU_BOURREAU = meleeWeapon("hache_du_bourreau", 1000, 9.0, -3.2, OmbresWeaponItem.Power.EXECUTIONER);
    public static final RegistryObject<Item> HACHE_TELLURIQUE = meleeWeapon("hache_tellurique", 850, 8.0, -3.0, OmbresWeaponItem.Power.EARTH);
    public static final RegistryObject<Item> ARC_CHASSEUR_SPECTRAL = ITEMS.register("arc_chasseur_spectral", () -> new BowItem(new Item.Properties().stacksTo(1).durability(700)));
    public static final RegistryObject<Item> ARBALETE_MAUDITE = ITEMS.register("arbalete_maudite", () -> new CrossbowItem(new Item.Properties().stacksTo(1).durability(800)));
    public static final RegistryObject<Item> BATON_DES_ANCIENS = meleeWeapon("baton_des_anciens", 650, 5.0, -2.0, OmbresWeaponItem.Power.ANCIENT);
    public static final RegistryObject<Item> DAGUE_DU_NEANT = meleeWeapon("dague_du_neant", 600, 5.0, -1.5, OmbresWeaponItem.Power.VOID);
    public static final RegistryObject<Item> LANCE_DU_GARDIEN = meleeWeapon("lance_du_gardien", 850, 7.0, -2.7, OmbresWeaponItem.Power.GUARDIAN);

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("ombres_sauvages",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.ombres_sauvages"))
                    .icon(() -> new ItemStack(EPEE_DES_DAMNES.get()))
                    .displayItems((parameters, output) -> ITEMS.getEntries()
                            .forEach(item -> output.accept(item.get())))
                    .build());

    private static RegistryObject<Item> material(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static RegistryObject<Item> meleeWeapon(String name, int durability,
                                                     double damage, double attackSpeed, OmbresWeaponItem.Power power) {
        ItemAttributeModifiers attributes = ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MOD_ID, name + "_damage"),
                                damage, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(ResourceLocation.fromNamespaceAndPath(MOD_ID, name + "_speed"),
                                attackSpeed, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
        return ITEMS.register(name, () -> new OmbresWeaponItem(new Item.Properties()
                .stacksTo(1).durability(durability).attributes(attributes), power));
    }

    public OmbresSauvages(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}
