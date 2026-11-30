// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zif extends aof {
    private static final zif zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zif zifVar = new zif();
        zzb = zifVar;
        aof.e(zif.class, zifVar);
    }

    @Override // aof
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            sh5 sh5Var = sh5.w;
            return new xpf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", sh5Var, "zzf", sh5Var});
        }
        if (i2 == 3) {
            return new zif();
        }
        if (i2 == 4) {
            return new bif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
