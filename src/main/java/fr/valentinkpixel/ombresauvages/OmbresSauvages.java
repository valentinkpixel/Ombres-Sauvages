package fr.valentinkpixel.ombresauvages;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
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

    // Première collection d'armes : objets uniques, durables et disponibles en créatif.
    public static final RegistryObject<Item> EPEE_DES_DAMNES = weapon("epee_des_damnes", 900);
    public static final RegistryObject<Item> LAME_DES_BRUMES = weapon("lame_des_brumes", 720);
    public static final RegistryObject<Item> ESPADON_ROI_CENDRES = weapon("espadon_roi_des_cendres", 1200);
    public static final RegistryObject<Item> HACHE_DU_BOURREAU = weapon("hache_du_bourreau", 1000);
    public static final RegistryObject<Item> HACHE_TELLURIQUE = weapon("hache_tellurique", 850);
    public static final RegistryObject<Item> ARC_CHASSEUR_SPECTRAL = weapon("arc_chasseur_spectral", 700);
    public static final RegistryObject<Item> ARBALETE_MAUDITE = weapon("arbalete_maudite", 800);
    public static final RegistryObject<Item> BATON_DES_ANCIENS = weapon("baton_des_anciens", 650);
    public static final RegistryObject<Item> DAGUE_DU_NEANT = weapon("dague_du_neant", 600);
    public static final RegistryObject<Item> LANCE_DU_GARDIEN = weapon("lance_du_gardien", 850);

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("ombres_sauvages",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.ombres_sauvages"))
                    .icon(() -> new ItemStack(EPEE_DES_DAMNES.get()))
                    .displayItems((parameters, output) -> ITEMS.getEntries()
                            .forEach(item -> output.accept(item.get())))
                    .build());

    private static RegistryObject<Item> weapon(String name, int durability) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().stacksTo(1).durability(durability)));
    }

    public OmbresSauvages(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}
