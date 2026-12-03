// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class vjf extends cqf {
    private static final vjf zzb;
    private int zzd;
    private long zze;
    private iqf zzf;
    private iqf zzg;

    static {
        vjf vjfVar = new vjf();
        zzb = vjfVar;
        cqf.e(vjf.class, vjfVar);
    }

    public vjf() {
        grf grfVar = grf.d;
        this.zzf = grfVar;
        this.zzg = grfVar;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vjf();
        }
        if (i2 == 4) {
            return new cke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
