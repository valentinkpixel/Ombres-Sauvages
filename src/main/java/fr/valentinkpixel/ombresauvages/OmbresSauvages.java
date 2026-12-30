package fr.valentinkpixel.ombresauvages;

import net.minecraft.world.item.Item;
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

    public static final RegistryObject<Item> EPEE_DES_DAMNES = item("epee_des_damnes");
    public static final RegistryObject<Item> LAME_DES_BRUMES = item("lame_des_brumes");
    public static final RegistryObject<Item> ESPADON_ROI_CENDRES = item("espadon_roi_des_cendres");
    public static final RegistryObject<Item> HACHE_DU_BOURREAU = item("hache_du_bourreau");
    public static final RegistryObject<Item> HACHE_TELLURIQUE = item("hache_tellurique");
    public static final RegistryObject<Item> ARC_CHASSEUR_SPECTRAL = item("arc_chasseur_spectral");
    public static final RegistryObject<Item> ARBALETE_MAUDITE = item("arbalete_maudite");
    public static final RegistryObject<Item> BATON_DES_ANCIENS = item("baton_des_anciens");
    public static final RegistryObject<Item> DAGUE_DU_NEANT = item("dague_du_neant");
    public static final RegistryObject<Item> LANCE_DU_GARDIEN = item("lance_du_gardien");

    private static RegistryObject<Item> item(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    public OmbresSauvages(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
        ITEMS.register(modBus);
    }
}
