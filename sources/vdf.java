// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vdf extends imf {
    private static final vdf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        vdf vdfVar = new vdf();
        zzb = vdfVar;
        imf.e(vdf.class, vdfVar);
    }

    public static tdf l() {
        return (tdf) zzb.j();
    }

    public static /* synthetic */ void m(vdf vdfVar, String str) {
        str.getClass();
        vdfVar.zzd |= 1;
        vdfVar.zze = str;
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
            return new vdf();
        }
        if (i2 == 4) {
            return new tdf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
