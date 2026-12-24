// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vwf extends h7g {
    private static final vwf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        vwf vwfVar = new vwf();
        zzb = vwfVar;
        h7g.e(vwf.class, vwfVar);
    }

    public static twf l() {
        return (twf) zzb.j();
    }

    public static /* synthetic */ void m(vwf vwfVar, int i) {
        vwfVar.zzd |= 2;
        vwfVar.zzf = i;
    }

    public static /* synthetic */ void n(vwf vwfVar, int i) {
        vwfVar.zzd |= 4;
        vwfVar.zzg = i;
    }

    public static /* synthetic */ void o(vwf vwfVar, boolean z) {
        vwfVar.zzd |= 8;
        vwfVar.zzh = z;
    }

    public static /* synthetic */ void p(vwf vwfVar, int i) {
        vwfVar.zze = i - 1;
        vwfVar.zzd |= 1;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", nu7.w, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new vwf();
        }
        if (i2 == 4) {
            return new twf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
