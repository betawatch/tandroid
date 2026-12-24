// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y2g extends h7g {
    private static final y2g zzb;
    private int zzd;
    private String zze = "";

    static {
        y2g y2gVar = new y2g();
        zzb = y2gVar;
        h7g.e(y2g.class, y2gVar);
    }

    @Override // h7g
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new e9g(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new y2g();
        }
        if (i2 == 4) {
            return new i1g(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
