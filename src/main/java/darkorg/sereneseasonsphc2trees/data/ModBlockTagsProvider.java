package darkorg.sereneseasonsphc2trees.data;

import darkorg.sereneseasonsphc2trees.SereneSeasonsPHC2Trees;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import sereneseasons.init.ModTags;

import java.util.concurrent.CompletableFuture;

import static com.pam.pamhc2trees.init.BlockRegistration.*;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput pPackOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, ExistingFileHelper pExistingFileHelper) {
        super(pPackOutput, pLookupProvider, SereneSeasonsPHC2Trees.MOD_ID, pExistingFileHelper);
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider pProvider) {
        tag(ModTags.Blocks.AUTUMN_CROPS).add(pamacorn.get(),
                pamalmond.get(),
                pamapple.get(),
                pambreadfruit.get(),
                pamcandlenut.get(),
                pamchestnut.get(),
                pamdate.get(),
                pamdragonfruit.get(),
                pamfig.get(),
                pamguava.get(),
                pamhazelnut.get(),
                pamjackfruit.get(),
                pamnutmeg.get(),
                pamolive.get(),
                pampassionfruit.get(),
                pampawpaw.get(),
                pampear.get(),
                pampecan.get(),
                pampeppercorn.get(),
                pampersimmon.get(),
                pampinenut.get(),
                pampistachio.get(),
                pampomegranate.get(),
                pamrambutan.get(),
                pamsoursop.get(),
                pamspiderweb.get(),
                pamstarfruit.get(),
                pamwalnut.get(),

                acorn_sapling.get(),
                almond_sapling.get(),
                apple_sapling.get(),
                breadfruit_sapling.get(),
                candlenut_sapling.get(),
                chestnut_sapling.get(),
                date_sapling.get(),
                dragonfruit_sapling.get(),
                fig_sapling.get(),
                guava_sapling.get(),
                hazelnut_sapling.get(),
                jackfruit_sapling.get(),
                nutmeg_sapling.get(),
                olive_sapling.get(),
                passionfruit_sapling.get(),
                pawpaw_sapling.get(),
                pear_sapling.get(),
                pecan_sapling.get(),
                peppercorn_sapling.get(),
                persimmon_sapling.get(),
                pinenut_sapling.get(),
                pistachio_sapling.get(),
                pomegranate_sapling.get(),
                rambutan_sapling.get(),
                soursop_sapling.get(),
                spiderweb_sapling.get(),
                starfruit_sapling.get(),
                walnut_sapling.get());

        tag(ModTags.Blocks.SPRING_CROPS).add(pamcashew.get(),
                pamcherry.get(),
                pamgrapefruit.get(),
                pamlemon.get(),
                pammaple.get(),
                pamorange.get(),
                pampeppercorn.get(),
                pamtamarind.get(),

                cashew_sapling.get(),
                cherry_sapling.get(),
                grapefruit_sapling.get(),
                lemon_sapling.get(),
                maple_sapling.get(),
                orange_sapling.get(),
                peppercorn_sapling.get(),
                tamarind_sapling.get());

        tag(ModTags.Blocks.SUMMER_CROPS).add(pamalmond.get(),
                pamapple.get(),
                pamapricot.get(),
                pamavocado.get(),
                pambreadfruit.get(),
                pamcherry.get(),
                pamcinnamon.get(),
                pamdragonfruit.get(),
                pamdurian.get(),
                pamfig.get(),
                pamgooseberry.get(),
                pamguava.get(),
                pamjackfruit.get(),
                pamlime.get(),
                pamlychee.get(),
                pammango.get(),
                pamnutmeg.get(),
                pampaperbark.get(),
                pampassionfruit.get(),
                pampawpaw.get(),
                pampeach.get(),
                pampear.get(),
                pampistachio.get(),
                pamplum.get(),
                pamrambutan.get(),
                pamtamarind.get(),

                almond_sapling.get(),
                apple_sapling.get(),
                apricot_sapling.get(),
                avocado_sapling.get(),
                breadfruit_sapling.get(),
                cherry_sapling.get(),
                cinnamon_sapling.get(),
                dragonfruit_sapling.get(),
                durian_sapling.get(),
                fig_sapling.get(),
                gooseberry_sapling.get(),
                guava_sapling.get(),
                jackfruit_sapling.get(),
                lime_sapling.get(),
                lychee_sapling.get(),
                mango_sapling.get(),
                nutmeg_sapling.get(),
                paperbark_sapling.get(),
                passionfruit_sapling.get(),
                pawpaw_sapling.get(),
                peach_sapling.get(),
                pear_sapling.get(),
                pistachio_sapling.get(),
                plum_sapling.get(),
                rambutan_sapling.get(),
                tamarind_sapling.get());

        tag(ModTags.Blocks.WINTER_CROPS).add(
                pamdate.get(),
                pamgrapefruit.get(),
                pamlemon.get(),
                pamorange.get(),
                pamvanillabean.get(),

                date_sapling.get(),
                grapefruit_sapling.get(),
                lemon_sapling.get(),
                orange_sapling.get(),
                vanillabean_sapling.get());

        tag(ModTags.Blocks.YEAR_ROUND_CROPS).add(
                pambanana.get(),
                pamcoconut.get(),
                pampapaya.get(),

                banana_sapling.get(),
                coconut_sapling.get(),
                papaya_sapling.get());
    }

}
