// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xff extends cqf {
    private static final xff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        xff xffVar = new xff();
        zzb = xffVar;
        cqf.e(xff.class, xffVar);
    }

    public static vff l() {
        return (vff) zzb.j();
    }

    public static /* synthetic */ void m(xff xffVar, int i) {
        xffVar.zzd |= 2;
        xffVar.zzf = i;
    }

    public static /* synthetic */ void n(xff xffVar, int i) {
        xffVar.zzd |= 4;
        xffVar.zzg = i;
    }

    public static /* synthetic */ void o(xff xffVar, int i) {
        xffVar.zzd |= 8;
        xffVar.zzh = i;
    }

    public static /* synthetic */ void p(xff xffVar, int i) {
        xffVar.zze = i - 1;
        xffVar.zzd |= 1;
    }

    @Override // cqf
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zrf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", lj5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new xff();
        }
        if (i2 == 4) {
            return new vff(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
