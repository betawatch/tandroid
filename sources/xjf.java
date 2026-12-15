// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xjf extends luf {
    private static final xjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        xjf xjfVar = new xjf();
        zzb = xjfVar;
        luf.e(xjf.class, xjfVar);
    }

    public static wjf l() {
        return (wjf) zzb.j();
    }

    public static /* synthetic */ void m(xjf xjfVar, int i) {
        xjfVar.zzd |= 2;
        xjfVar.zzf = i;
    }

    public static /* synthetic */ void n(xjf xjfVar, int i) {
        xjfVar.zzd |= 4;
        xjfVar.zzg = i;
    }

    public static /* synthetic */ void o(xjf xjfVar, boolean z) {
        xjfVar.zzd |= 8;
        xjfVar.zzh = z;
    }

    public static /* synthetic */ void p(xjf xjfVar, int i) {
        xjfVar.zze = i - 1;
        xjfVar.zzd |= 1;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new xjf();
        }
        if (i2 == 4) {
            return new wjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
