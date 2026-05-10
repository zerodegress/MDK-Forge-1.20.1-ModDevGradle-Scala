package com.example.examplemod

import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import net.minecraftforge.common.ForgeConfigSpec
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.config.ModConfigEvent

import scala.jdk.CollectionConverters._

@Mod.EventBusSubscriber(modid = ExampleMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
object Config {
    private val BUILDER: ForgeConfigSpec.Builder = new ForgeConfigSpec.Builder()

    private val LOG_DIRT_BLOCK: ForgeConfigSpec.BooleanValue = BUILDER
        .comment("Whether to log the dirt block on common setup")
        .define("logDirtBlock", true)

    private val MAGIC_NUMBER: ForgeConfigSpec.IntValue = BUILDER
        .comment("A magic number")
        .defineInRange("magicNumber", 42, 0, Integer.MAX_VALUE)

    final val MAGIC_NUMBER_INTRODUCTION: ForgeConfigSpec.ConfigValue[String] = BUILDER
        .comment("What you want the introduction message to be for the magic number")
        .define("magicNumberIntroduction", "The magic number is... ")

    private val ITEM_STRINGS: ForgeConfigSpec.ConfigValue[java.util.List[_ <: String]] = BUILDER
        .comment("A list of items to log on common setup.")
        .defineListAllowEmpty("items", java.util.List.of("minecraft:iron_ingot"), (obj: AnyRef) => validateItemName(obj))

    final val SPEC: ForgeConfigSpec = BUILDER.build()

    var logDirtBlock: Boolean = true
    var magicNumber: Int = 42
    var magicNumberIntroduction: String = "The magic number is... "
    var items: java.util.Set[Item] = java.util.Set.of()

    private def validateItemName(obj: AnyRef): Boolean = obj match {
        case itemName: String => BuiltInRegistries.ITEM.containsKey(new ResourceLocation(itemName))
        case _ => false
    }

    @SubscribeEvent
    def onLoad(event: ModConfigEvent): Unit = {
        logDirtBlock = LOG_DIRT_BLOCK.get()
        magicNumber = MAGIC_NUMBER.get()
        magicNumberIntroduction = MAGIC_NUMBER_INTRODUCTION.get()

        items = ITEM_STRINGS.get().asScala
            .map(itemName => BuiltInRegistries.ITEM.get(new ResourceLocation(itemName)))
            .toSet
            .asJava
    }
}
