package com.blockforge.think;
import net.minecraft.core.BlockPos;import net.minecraft.core.particles.ParticleTypes;import net.minecraft.util.RandomSource;import net.minecraft.world.effect.*;import net.minecraft.world.entity.*;import net.minecraft.world.entity.player.Player;import net.minecraft.world.level.*;import net.minecraft.world.level.block.*;import net.minecraft.world.level.block.state.*;import net.minecraft.world.phys.shapes.*;
public class Block0 extends FallingBlock{
static final VoxelShape SHAPE=make();
static VoxelShape make(){VoxelShape s=Shapes.empty();int[][] a={{6,0,2,10,12,14},{4,0,4,6,12,12},{10,0,4,12,12,12},{2,0,6,4,12,10},{12,0,6,14,12,10},{6,2,0,10,12,2},{2,2,2,6,12,4},{10,2,2,14,12,4},{2,2,4,4,12,6},{12,2,4,14,12,6},{0,2,6,2,12,10},{14,2,6,16,12,10},{2,2,10,4,12,14},{12,2,10,14,12,14},{4,2,12,6,12,14},{10,2,12,12,12,14},{6,2,14,10,12,16},{4,4,0,6,12,2},{10,4,0,12,12,2},{0,4,4,2,12,6},{14,4,4,16,12,6},{0,4,10,2,12,12},{14,4,10,16,12,12},{4,4,14,6,12,16},{10,4,14,12,12,16},{2,6,0,4,8,2},{12,6,0,14,10,2},{0,6,2,2,10,4},{14,6,2,16,8,4},{0,6,12,2,8,14},{14,6,12,16,10,14},{2,6,14,4,10,16},{12,6,14,14,8,16}};for(int[] b:a)s=Shapes.or(s,Block.box(b[0],b[1],b[2],b[3],b[4],b[5]));return s;}
public Block0(BlockBehaviour.Properties p){super(p);}
@Override public VoxelShape getShape(BlockState s,BlockGetter g,BlockPos p,CollisionContext c){return SHAPE;}
@Override public void stepOn(Level l,BlockPos p,BlockState s,Entity e){if(!l.isClientSide&&e instanceof LivingEntity le){le.addEffect(new MobEffectInstance(MobEffects.POISON,100,0));le.hurt(l.damageSources().hotFloor(),1f);var d=le.getDeltaMovement();le.setDeltaMovement(d.x,1.2,d.z);le.hurtMarked=true;}super.stepOn(l,p,s,e);}
@Override public void fallOn(Level l,BlockState s,BlockPos p,Entity e,float d){}
@Override public void updateEntityAfterFallOn(BlockGetter g,Entity e){var d=e.getDeltaMovement();if(d.y<0&&!e.isSuppressingBounce())e.setDeltaMovement(d.x,-d.y*0.9,d.z);else super.updateEntityAfterFallOn(g,e);}
@Override public void playerWillDestroy(Level l,BlockPos p,BlockState s,Player pl){super.playerWillDestroy(l,p,s,pl);if(!l.isClientSide)l.explode(null,p.getX()+.5,p.getY()+.5,p.getZ()+.5,3f,Level.ExplosionInteraction.BLOCK);}
}
