// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vjf extends buf {
    private static final vjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        vjf vjfVar = new vjf();
        zzb = vjfVar;
        buf.e(vjf.class, vjfVar);
    }

    public static tjf l() {
        return (tjf) zzb.j();
    }

    public static /* synthetic */ void m(vjf vjfVar, int i) {
        vjfVar.zzd |= 2;
        vjfVar.zzf = i;
    }

    public static /* synthetic */ void n(vjf vjfVar, int i) {
        vjfVar.zzd |= 4;
        vjfVar.zzg = i;
    }

    public static /* synthetic */ void o(vjf vjfVar, int i) {
        vjfVar.zzd |= 8;
        vjfVar.zzh = i;
    }

    public static /* synthetic */ void p(vjf vjfVar, int i) {
        vjfVar.zze = i - 1;
        vjfVar.zzd |= 1;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", xl5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new vjf();
        }
        if (i2 == 4) {
            return new tjf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
