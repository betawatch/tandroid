// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xlf extends luf {
    private static final xlf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        xlf xlfVar = new xlf();
        zzb = xlfVar;
        luf.e(xlf.class, xlfVar);
    }

    public static vlf l() {
        return (vlf) zzb.j();
    }

    public static /* synthetic */ void m(xlf xlfVar, String str) {
        str.getClass();
        xlfVar.zzd |= 1;
        xlfVar.zze = str;
    }

    @Override // luf
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new iwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new xlf();
        }
        if (i2 == 4) {
            return new vlf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
