// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xhi extends asi {
    private static final xhi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        xhi xhiVar = new xhi();
        zzb = xhiVar;
        asi.e(xhi.class, xhiVar);
    }

    public static vhi l() {
        return (vhi) zzb.j();
    }

    public static /* synthetic */ void m(xhi xhiVar, int i) {
        xhiVar.zzd |= 2;
        xhiVar.zzf = i;
    }

    public static /* synthetic */ void n(xhi xhiVar, int i) {
        xhiVar.zzd |= 4;
        xhiVar.zzg = i;
    }

    public static /* synthetic */ void o(xhi xhiVar, int i) {
        xhiVar.zzd |= 8;
        xhiVar.zzh = i;
    }

    public static /* synthetic */ void p(xhi xhiVar, int i) {
        xhiVar.zze = i - 1;
        xhiVar.zzd |= 1;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", ojh.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new xhi();
        }
        if (i2 == 4) {
            return new vhi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
