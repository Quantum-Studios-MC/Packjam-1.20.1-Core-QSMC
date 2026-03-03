package net.qsmc.bank;

import net.minecraft.nbt.CompoundTag;

public class PlayerCash {
    private int cash;
    private final int MIN_CASH = 0;

    public int getCash() {
        return cash;
    }

    public void setCash(int cash) {
        this.cash = cash;
    }

    public void addCash(int cash) {
        this.cash += cash;
    }

    public void subCash(int cash) {
        this.cash = Math.max(this.cash - cash, MIN_CASH);
    }

    public void copyFrom(PlayerCash source) {
        this.cash = source.cash;
    }

    public void saveNBTData(CompoundTag tag) {
        tag.putInt("cash", cash);
    }

    public void loadNBTData(CompoundTag tag) {
        cash = tag.getInt("cash");
    }
}
