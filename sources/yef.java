// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yef extends aof {
    private static final yef zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        yef yefVar = new yef();
        zzb = yefVar;
        aof.e(yef.class, yefVar);
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", obf.r, "zzf", jfe.h});
        }
        if (i2 == 3) {
            return new yef();
        }
        if (i2 == 4) {
            return new bie(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
