// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wnf extends xxf {
    private static final wnf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        wnf wnfVar = new wnf();
        zzb = wnfVar;
        xxf.e(wnf.class, wnfVar);
    }

    public static unf l() {
        return (unf) zzb.j();
    }

    public static /* synthetic */ void m(wnf wnfVar, int i) {
        wnfVar.zzd |= 2;
        wnfVar.zzf = i;
    }

    public static /* synthetic */ void n(wnf wnfVar, int i) {
        wnfVar.zze = i - 1;
        wnfVar.zzd |= 1;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", qof.y, "zzf"});
        }
        if (i2 == 3) {
            return new wnf();
        }
        if (i2 == 4) {
            return new unf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
