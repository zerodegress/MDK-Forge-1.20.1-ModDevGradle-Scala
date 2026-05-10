package com.example.examplemod

import com.mojang.logging.LogUtils
import net.minecraft.client.Minecraft
import net.minecraft.core.registries.Registries
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.{BlockItem, CreativeModeTab, CreativeModeTabs, Item}
import net.minecraft.world.level.block.{Block, Blocks}
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.material.MapColor
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent
import net.minecraftforge.event.server.ServerStartingEvent
import net.minecraftforge.eventbus.api.{IEventBus, SubscribeEvent}
import net.minecraftforge.fml.ModLoadingContext
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.config.ModConfig
import net.minecraftforge.fml.event.lifecycle.{FMLClientSetupEvent, FMLCommonSetupEvent}
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
import net.minecraftforge.registries.{DeferredRegister, ForgeRegistries, RegistryObject}
import org.slf4j.Logger

@Mod(ExampleMod.MODID)
class ExampleMod {
    private val modEventBus: IEventBus = FMLJavaModLoadingContext.get().getModEventBus()

    modEventBus.addListener(this.commonSetup)
    ExampleMod.BLOCKS.register(modEventBus)
    ExampleMod.ITEMS.register(modEventBus)
    ExampleMod.CREATIVE_MODE_TABS.register(modEventBus)
    MinecraftForge.EVENT_BUS.register(this)
    modEventBus.addListener(this.addCreative)
    ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC)

    private def commonSetup(event: FMLCommonSetupEvent): Unit = {
        ExampleMod.LOGGER.info("HELLO FROM COMMON SETUP")

        if (Config.logDirtBlock)
            ExampleMod.LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT))

        ExampleMod.LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber)

        Config.items.forEach(item => ExampleMod.LOGGER.info("ITEM >> {}", item.toString))
    }

    private def addCreative(event: BuildCreativeModeTabContentsEvent): Unit = {
        if (event.getTabKey == CreativeModeTabs.BUILDING_BLOCKS)
            event.accept(ExampleMod.EXAMPLE_BLOCK_ITEM.get())
    }

    @SubscribeEvent
    def onServerStarting(event: ServerStartingEvent): Unit = {
        ExampleMod.LOGGER.info("HELLO from server starting")
    }
}

object ExampleMod {
    final val MODID = "examplemod"
    final val LOGGER: Logger = LogUtils.getLogger()

    final val BLOCKS: DeferredRegister[Block] = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID)
    final val ITEMS: DeferredRegister[Item] = DeferredRegister.create(ForgeRegistries.ITEMS, MODID)
    final val CREATIVE_MODE_TABS: DeferredRegister[CreativeModeTab] = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID)

    final val EXAMPLE_BLOCK: RegistryObject[Block] = BLOCKS.register("example_block", () => new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)))
    final val EXAMPLE_BLOCK_ITEM: RegistryObject[Item] = ITEMS.register("example_block", () => new BlockItem(EXAMPLE_BLOCK.get(), new Item.Properties()))

    final val EXAMPLE_ITEM: RegistryObject[Item] = ITEMS.register("example_item", () => new Item(new Item.Properties().food(new FoodProperties.Builder()
        .alwaysEat().nutrition(1).saturationMod(2f).build())))

    final val EXAMPLE_TAB: RegistryObject[CreativeModeTab] = CREATIVE_MODE_TABS.register("example_tab", () => CreativeModeTab.builder()
        .withTabsBefore(CreativeModeTabs.COMBAT)
        .icon(() => EXAMPLE_ITEM.get().getDefaultInstance)
        .displayItems((_, output) => {
            output.accept(EXAMPLE_ITEM.get())
        }).build())
}

@Mod.EventBusSubscriber(modid = ExampleMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Array(Dist.CLIENT))
object ClientModEvents {
    @SubscribeEvent
    def onClientSetup(event: FMLClientSetupEvent): Unit = {
        ExampleMod.LOGGER.info("HELLO FROM CLIENT SETUP")
        ExampleMod.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser.getName)
    }
}
