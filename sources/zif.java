// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zif extends luf {
    private static final zif zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zif zifVar = new zif();
        zzb = zifVar;
        luf.e(zif.class, zifVar);
    }

    public static wif l() {
        return (wif) zzb.j();
    }

    public static /* synthetic */ void m(zif zifVar, String str) {
        str.getClass();
        zifVar.zzd |= 1;
        zifVar.zze = str;
    }

    public static /* synthetic */ void n(zif zifVar, String str) {
        str.getClass();
        zifVar.zzd |= 2;
        zifVar.zzf = str;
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
            return new zif();
        }
        if (i2 == 4) {
            return new wif(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
