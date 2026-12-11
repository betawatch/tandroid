// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class znf extends isf {
    private static final znf zzb;
    private int zzd;
    private String zze = "";

    static {
        znf znfVar = new znf();
        zzb = znfVar;
        isf.e(znf.class, znfVar);
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new znf();
        }
        if (i2 == 4) {
            return new jmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
