// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xih extends oqh {
    private static final xih zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        xih xihVar = new xih();
        zzb = xihVar;
        oqh.e(xih.class, xihVar);
    }

    @Override // oqh
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lsh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", wph.s, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new xih();
        }
        if (i2 == 4) {
            return new pkg(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
