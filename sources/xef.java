// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xef extends cpf {
    private static final xef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        xef xefVar = new xef();
        zzb = xefVar;
        cpf.e(xef.class, xefVar);
    }

    public static vef l() {
        return (vef) zzb.j();
    }

    public static /* synthetic */ void m(xef xefVar, int i) {
        xefVar.zzd |= 2;
        xefVar.zzf = i;
    }

    public static /* synthetic */ void n(xef xefVar, int i) {
        xefVar.zzd |= 4;
        xefVar.zzg = i;
    }

    public static /* synthetic */ void o(xef xefVar, int i) {
        xefVar.zzd |= 8;
        xefVar.zzh = i;
    }

    public static /* synthetic */ void p(xef xefVar, int i) {
        xefVar.zze = i - 1;
        xefVar.zzd |= 1;
    }

    @Override // cpf
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zqf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", qi5.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new xef();
        }
        if (i2 == 4) {
            return new vef(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
