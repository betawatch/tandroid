// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xgf extends isf {
    private static final xgf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        xgf xgfVar = new xgf();
        zzb = xgfVar;
        isf.e(xgf.class, xgfVar);
    }

    public static ugf l() {
        return (ugf) zzb.j();
    }

    public static /* synthetic */ void m(xgf xgfVar, String str) {
        str.getClass();
        xgfVar.zzd |= 1;
        xgfVar.zze = str;
    }

    public static /* synthetic */ void n(xgf xgfVar, String str) {
        str.getClass();
        xgfVar.zzd |= 2;
        xgfVar.zzf = str;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new xgf();
        }
        if (i2 == 4) {
            return new ugf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
