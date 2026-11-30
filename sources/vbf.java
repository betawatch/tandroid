// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vbf extends imf {
    private static final vbf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        vbf vbfVar = new vbf();
        zzb = vbfVar;
        imf.e(vbf.class, vbfVar);
    }

    public static tbf l() {
        return (tbf) zzb.j();
    }

    public static /* synthetic */ void m(vbf vbfVar, int i) {
        vbfVar.zzd |= 2;
        vbfVar.zzf = i;
    }

    public static /* synthetic */ void n(vbf vbfVar, int i) {
        vbfVar.zzd |= 4;
        vbfVar.zzg = i;
    }

    public static /* synthetic */ void o(vbf vbfVar, boolean z) {
        vbfVar.zzd |= 8;
        vbfVar.zzh = z;
    }

    public static /* synthetic */ void p(vbf vbfVar, int i) {
        vbfVar.zze = i - 1;
        vbfVar.zzd |= 1;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", zj2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new vbf();
        }
        if (i2 == 4) {
            return new tbf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
