// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wvf extends h7g {
    private static final wvf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        wvf wvfVar = new wvf();
        zzb = wvfVar;
        h7g.e(wvf.class, wvfVar);
    }

    public static tvf l() {
        return (tvf) zzb.j();
    }

    public static /* synthetic */ void m(wvf wvfVar, String str) {
        str.getClass();
        wvfVar.zzd |= 1;
        wvfVar.zze = str;
    }

    public static /* synthetic */ void n(wvf wvfVar, String str) {
        str.getClass();
        wvfVar.zzd |= 2;
        wvfVar.zzf = str;
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new wvf();
        }
        if (i2 == 4) {
            return new tvf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
