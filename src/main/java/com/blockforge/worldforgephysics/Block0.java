package com.blockforge.worldforgephysics;
import net.minecraft.core.BlockPos;import net.minecraft.core.particles.ParticleTypes;import net.minecraft.util.RandomSource;import net.minecraft.world.effect.*;import net.minecraft.world.entity.*;import net.minecraft.world.entity.player.Player;import net.minecraft.world.level.*;import net.minecraft.world.level.block.*;import net.minecraft.world.level.block.state.*;import net.minecraft.world.phys.shapes.*;
public class Block0 extends Block{
static final VoxelShape SHAPE=make();
static VoxelShape make(){VoxelShape s=Shapes.empty();int[][] a={{0,0,0,16,2,16},{2,2,2,14,4,14},{2,4,2,14,6,14},{3,6,3,13,8,13},{4,8,4,12,10,12},{5,10,5,11,12,11},{6,12,6,10,13,10},{7,13,7,9,14,9},{8,14,8,9,15,9},{2,4,2,14,12,3},{2,4,13,14,12,14},{2,4,2,3,12,14},{13,4,2,14,12,14},{1,4,1,2,5,2},{14,4,1,15,5,2},{1,4,13,2,5,14},{14,4,13,15,5,14},{2,6,2,3,9,3},{13,6,2,14,9,3},{2,6,13,3,9,14},{13,6,13,14,9,14},{3,8,3,4,11,4},{12,8,3,13,11,4},{3,8,12,4,11,13},{12,8,12,13,11,13},{7,4,7,9,12,8},{2,8,2,14,9,3},{2,8,13,14,9,14},{2,8,2,3,9,14},{13,8,2,14,9,14},{5,5,5,11,6,11},{6,7,6,10,8,10},{7,9,7,9,10,9}};for(int[] b:a)s=Shapes.or(s,Block.box(b[0],b[1],b[2],b[3],b[4],b[5]));return s;}
public Block0(BlockBehaviour.Properties p){super(p);}
@Override public VoxelShape getShape(BlockState s,BlockGetter g,BlockPos p,CollisionContext c){return SHAPE;}
}
