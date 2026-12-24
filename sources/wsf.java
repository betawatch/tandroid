// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wsf extends xxf {
    private static final wsf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        wsf wsfVar = new wsf();
        zzb = wsfVar;
        xxf.e(wsf.class, wsfVar);
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            nm5 nm5Var = nm5.w;
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", nm5Var, "zzf", nm5Var});
        }
        if (i2 == 3) {
            return new wsf();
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
