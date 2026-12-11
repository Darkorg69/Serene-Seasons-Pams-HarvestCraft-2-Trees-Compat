package darkorg.sereneseasonsphc2trees.data;

import darkorg.sereneseasonsphc2trees.SereneSeasonsPHC2Trees;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import sereneseasons.init.ModTags;

import java.util.concurrent.CompletableFuture;

import static com.pam.pamhc2trees.init.ItemRegistration.*;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput pPackOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTagsLookupProvider, ExistingFileHelper pExistingFileHelper) {
        super(pPackOutput, pLookupProvider, pBlockTagsLookupProvider, SereneSeasonsPHC2Trees.MOD_ID, pExistingFileHelper);
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider pProvider) {
        tag(ModTags.Items.AUTUMN_CROPS).add(
                acornitem.get(),
                almonditem.get(),
                breadfruititem.get(),
                candlenutitem.get(),
                chestnutitem.get(),
                dateitem.get(),
                dragonfruititem.get(),
                figitem.get(),
                guavaitem.get(),
                hazelnutitem.get(),
                jackfruititem.get(),
                nutmegitem.get(),
                oliveitem.get(),
                passionfruititem.get(),
                pawpawitem.get(),
                pearitem.get(),
                pecanitem.get(),
                peppercornitem.get(),
                persimmonitem.get(),
                pinenutitem.get(),
                pistachioitem.get(),
                pomegranateitem.get(),
                rambutanitem.get(),
                soursopitem.get(),
                starfruititem.get(),
                walnutitem.get());
        tag(ModTags.Items.SPRING_CROPS).add(
                cashewitem.get(),
                cherryitem.get(),
                grapefruititem.get(),
                lemonitem.get(),
                maplesyrupitem.get(),
                orangeitem.get(),
                peppercornitem.get(),
                tamarinditem.get());
        tag(ModTags.Items.SUMMER_CROPS).add(
                Items.APPLE,
                almonditem.get(),
                apricotitem.get(),
                avocadoitem.get(),
                breadfruititem.get(),
                cherryitem.get(),
                cinnamonitem.get(),
                dragonfruititem.get(),
                durianitem.get(),
                figitem.get(),
                gooseberryitem.get(),
                guavaitem.get(),
                jackfruititem.get(),
                limeitem.get(),
                lycheeitem.get(),
                mangoitem.get(),
                nutmegitem.get(),
                passionfruititem.get(),
                pawpawitem.get(),
                peachitem.get(),
                pearitem.get(),
                pistachioitem.get(),
                plumitem.get(),
                rambutanitem.get(),
                tamarinditem.get());
        tag(ModTags.Items.WINTER_CROPS).add(
                dateitem.get(),
                grapefruititem.get(),
                lemonitem.get(),
                orangeitem.get(),
                vanillabeanitem.get());
        tag(ModTags.Items.YEAR_ROUND_CROPS).add(
                bananaitem.get(),
                coconutitem.get(),
                papayaitem.get());
    }
}
