// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xye extends vhe {
    private static final xye zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        xye xyeVar = new xye();
        zzb = xyeVar;
        vhe.k(xye.class, xyeVar);
    }

    public static /* synthetic */ void n(xye xyeVar, String str) {
        xyeVar.zzd |= 8;
        xyeVar.zzh = str;
    }

    public static /* synthetic */ void o(xye xyeVar, String str) {
        str.getClass();
        xyeVar.zzd |= 2;
        xyeVar.zzf = str;
    }

    public static /* synthetic */ void p(xye xyeVar, int i) {
        xyeVar.zzd |= 16;
        xyeVar.zzi = i;
    }

    public static void q(xye xyeVar, int i) {
        xyeVar.zzg = l4c.e(i);
        xyeVar.zzd |= 4;
    }

    public static /* synthetic */ void r(xye xyeVar, int i) {
        xyeVar.zzd |= 1;
        xyeVar.zze = i;
    }

    public static eye s() {
        return (eye) zzb.f();
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", r6e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new xye();
        }
        if (i2 == 4) {
            return new eye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
