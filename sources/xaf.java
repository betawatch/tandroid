// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xaf extends imf {
    private static final xaf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        xaf xafVar = new xaf();
        zzb = xafVar;
        imf.e(xaf.class, xafVar);
    }

    public static uaf l() {
        return (uaf) zzb.j();
    }

    public static /* synthetic */ void m(xaf xafVar, String str) {
        str.getClass();
        xafVar.zzd |= 1;
        xafVar.zze = str;
    }

    public static /* synthetic */ void n(xaf xafVar, String str) {
        str.getClass();
        xafVar.zzd |= 2;
        xafVar.zzf = str;
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new xaf();
        }
        if (i2 == 4) {
            return new uaf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
