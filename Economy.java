package com.casino.mod;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.PacketDistributor;

public class Economy {
    public static final String KEY = "casino_money";
    public static final String INIT_KEY = "casino_initialized";
    public static final int START_MONEY = 500;
    public static final int SLOT_COST = 50;

    public static int get(ServerPlayer p) {
        return p.getPersistentData().getInt(KEY);
    }

    public static void set(ServerPlayer p, int value) {
        p.getPersistentData().putInt(KEY, Math.max(0, value));
        sync(p);
    }

    public static void add(ServerPlayer p, int delta) {
        set(p, get(p) + delta);
    }

    public static void sync(ServerPlayer p) {
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> p),
                new ModNetwork.SyncMoneyPacket(get(p)));
    }

    public static void showBalance(ServerPlayer p) {
        msg(p, "Баланс: " + get(p) + " руб.");
    }

    public static void playSlots(ServerPlayer p) {
        if (get(p) < SLOT_COST) {
            msg(p, "Недостаточно денег! Нужно " + SLOT_COST + " руб.");
            return;
        }
        add(p, -SLOT_COST);

        String[] symbols = {"7", "BAR", "ВИШНЯ", "ЛИМОН"};
        var r = p.getRandom();
        int a = r.nextInt(symbols.length);
        int b = r.nextInt(symbols.length);
        int c = r.nextInt(symbols.length);

        int win = 0;
        if (a == b && b == c) {
            win = (a == 0) ? 2000 : 500;
        } else if (a == b || b == c || a == c) {
            win = 100;
        }
        if (win > 0) {
            add(p, win);
        }

        String line = "[ " + symbols[a] + " | " + symbols[b] + " | " + symbols[c] + " ]";
        msg(p, line + (win > 0 ? "  Выигрыш: " + win + " руб.!" : "  Не повезло..."));
    }

    public static void coinflip(ServerPlayer p, int bet) {
        if (get(p) < bet) {
            msg(p, "Недостаточно денег для ставки " + bet + " руб.");
            return;
        }
        add(p, -bet);
        boolean won = p.getRandom().nextBoolean();
        if (won) {
            add(p, bet * 2);
            msg(p, "Монетка: орёл! Вы выиграли " + bet + " руб.");
        } else {
            msg(p, "Монетка: решка. Вы проиграли " + bet + " руб.");
        }
    }

    private static void msg(ServerPlayer p, String text) {
        p.sendSystemMessage(Component.literal(text));
    }
}
