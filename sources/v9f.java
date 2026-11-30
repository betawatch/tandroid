// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v9f extends imf {
    private static final mmf zzb = new wjd();
    private static final v9f zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private lmf zzh = jmf.d;

    static {
        v9f v9fVar = new v9f();
        zzd = v9fVar;
        imf.e(v9f.class, v9fVar);
    }

    @Override // imf
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fof(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", w6f.E});
        }
        if (i2 == 3) {
            return new v9f();
        }
        if (i2 == 4) {
            return new ige(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
