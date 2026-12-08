package com.starlight.starlighttreeexpansion.entity.custom;

import com.starlight.starlighttreeexpansion.StarlightTreeExpansion;
import com.starlight.starlighttreeexpansion.block.ModBlocks;
import com.starlight.starlighttreeexpansion.item.ModItems;
import com.starlight.starlighttreeexpansion.item.custom.SeedItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class SeedItemEntity extends ItemEntity
{

    public SeedItemEntity(EntityType<? extends ItemEntity> pEntityType, Level pLevel)
    {
        super(pEntityType, pLevel);
        setPickUpDelay(40);
    }
    public SeedItemEntity(Level pLevel, double pPosX, double pPosY, double pPosZ, ItemStack pItemStack)
    {
        super(pLevel, pPosX, pPosY, pPosZ, pItemStack);
        setPickUpDelay(40);
    }
    public SeedItemEntity(
            Level pLevel, double pPosX, double pPosY, double pPosZ, ItemStack pItemStack, double pDeltaX, double pDeltaY, double pDeltaZ
    )
    {
        this(EntityTypes.ITEM, pLevel);
        this.setPos(pPosX, pPosY, pPosZ);
        this.setItem(pItemStack);
        setPickUpDelay(40);

        this.lifespan = pItemStack.getEntityLifespan(pLevel);

        if(getOwner() != null)
        {
            float f1 = Mth.sin(getOwner().getXRot() * (float) (Math.PI / 180.0));
            float f2 = Mth.cos(getOwner().getXRot() * (float) (Math.PI / 180.0));
            float f3 = Mth.sin(getOwner().getYRot() * (float) (Math.PI / 180.0));
            float f4 = Mth.cos(getOwner().getYRot() * (float) (Math.PI / 180.0));
            float f5 = this.random.nextFloat() * (float) (Math.PI * 2);
            float f6 = 0.02F * this.random.nextFloat();
            this.setDeltaMovement(
                    (double)(-f3 * f2 * 0.3F) + Math.cos((double)f5) * (double)f6,
                    (double)(-f1 * 0.3F + 0.1F + (this.random.nextFloat() - this.random.nextFloat()) * 0.1F),
                    (double)(f4 * f2 * 0.3F) + Math.sin((double)f5) * (double)f6);
        }
    }

    @Override
    public boolean isAlwaysTicking() {
        return true;
    }
    @Override
    protected void checkSupportingBlock(boolean pOnGround, @Nullable Vec3 pMovement)
    {
        super.checkSupportingBlock(pOnGround, pMovement);

        //is on ground
        //is ground a dirt/grass block?
        //plant tree seedling/sapling block
        if(onGround())
        {
            BlockPos pos = this.getOnPos();
            BlockState state = this.level().getBlockState(pos);

            if(((SeedItem)this.getItem().getItem()).attemptSeedPlanting(pos, level(), state))
            {
                this.remove(RemovalReason.KILLED);
            }
        }
    }
}
