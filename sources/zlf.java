// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zlf extends cqf {
    private static final zlf zzb;
    private int zzd;
    private int zze;
    private kqf zzf;
    private kqf zzg;
    private int zzh;

    static {
        zlf zlfVar = new zlf();
        zzb = zlfVar;
        cqf.e(zlf.class, zlfVar);
    }

    public zlf() {
        yrf yrfVar = yrf.d;
        this.zzf = yrfVar;
        this.zzg = yrfVar;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", lpf.x, "zzf", fkf.class, "zzg", fkf.class, "zzh"});
        }
        if (i2 == 3) {
            return new zlf();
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
