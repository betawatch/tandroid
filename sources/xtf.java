// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xtf extends xxf {
    private static final xtf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private fyf zzg;
    private fyf zzh;
    private int zzi;

    static {
        xtf xtfVar = new xtf();
        zzb = xtfVar;
        xxf.e(xtf.class, xtfVar);
    }

    public xtf() {
        tzf tzfVar = tzf.d;
        this.zzg = tzfVar;
        this.zzh = tzfVar;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", bm2.y, "zzf", nm5.y, "zzg", jpf.class, "zzh", jpf.class, "zzi", bm2.r});
        }
        if (i2 == 3) {
            return new xtf();
        }
        if (i2 == 4) {
            return new xrf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
