package com.blockforge.worldforgephysics;
import net.minecraft.world.item.*;import net.minecraft.world.level.block.*;import net.minecraft.world.level.block.state.BlockBehaviour;import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;import net.minecraftforge.fml.common.Mod;import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;import net.minecraftforge.registries.*;
@Mod("worldforgephysics")
public class Main{
static final DeferredRegister<Block> BLOCKS=DeferredRegister.create(ForgeRegistries.BLOCKS,"worldforgephysics");
static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,"worldforgephysics");
static final RegistryObject<Block> B0=BLOCKS.register("detailed_pillar",()->new Block0(BlockBehaviour.Properties.of().strength(1.5f).noOcclusion()));
static final RegistryObject<Item> I0=ITEMS.register("detailed_pillar",()->new BlockItem(B0.get(),new Item.Properties()));
public Main(){var bus=FMLJavaModLoadingContext.get().getModEventBus();BLOCKS.register(bus);ITEMS.register(bus);bus.addListener(this::tab);}
void tab(BuildCreativeModeTabContentsEvent e){if(e.getTabKey()==CreativeModeTabs.BUILDING_BLOCKS){e.accept(I0);}}}
