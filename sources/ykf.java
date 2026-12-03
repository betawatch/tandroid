// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ykf extends cqf {
    private static final ykf zzb;
    private int zzd;
    private kqf zze;
    private kqf zzf;
    private nlf zzg;

    static {
        ykf ykfVar = new ykf();
        zzb = ykfVar;
        cqf.e(ykf.class, ykfVar);
    }

    public ykf() {
        yrf yrfVar = yrf.d;
        this.zze = yrfVar;
        this.zzf = yrfVar;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", wlf.class, "zzf", khf.class, "zzg"});
        }
        if (i2 == 3) {
            return new ykf();
        }
        if (i2 == 4) {
            return new dkf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
