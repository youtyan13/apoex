package com.youtyan.apoex.util;

import com.youtyan.apoex.IApoExMekanism;

public class ApoExContext {
    /**
     * The machine that is ticking. Clear it with {@code set(null)}, not {@code remove()}: this happens in every tick of
     * every Mekanism block, and {@code remove()} would make the next {@code set} create the entry again.
     */
    public static final ThreadLocal<IApoExMekanism> MEKANISM_TILE = new ThreadLocal<>();
}
