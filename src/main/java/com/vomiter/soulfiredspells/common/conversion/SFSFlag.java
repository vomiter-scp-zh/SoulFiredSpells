package com.vomiter.soulfiredspells.common.conversion;

public class SFSFlag implements AutoCloseable{
    private static final ThreadLocal<Boolean> ACTIVE = new ThreadLocal<>();
    private final Boolean previous;

    private SFSFlag(boolean converted) {
        previous = ACTIVE.get();
        ACTIVE.set(converted);
    }

    public static boolean shouldConvert(){
        return Boolean.TRUE.equals(ACTIVE.get());
    }

    public static SFSFlag enter(boolean converted) {
        return new SFSFlag(converted);
    }

    @Override
    public void close() {
        if (previous == null) ACTIVE.remove();
        else ACTIVE.set(previous);
    }
}
