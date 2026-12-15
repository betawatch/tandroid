// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xhf extends luf {
    private static final puf zzb = new asd();
    private static final xhf zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private ouf zzh = muf.d;

    static {
        xhf xhfVar = new xhf();
        zzd = xhfVar;
        luf.e(xhf.class, xhfVar);
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", yef.E});
        }
        if (i2 == 3) {
            return new xhf();
        }
        if (i2 == 4) {
            return new loe(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
