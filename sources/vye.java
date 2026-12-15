// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vye extends the {
    private static final vye zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        vye vyeVar = new vye();
        zzb = vyeVar;
        the.k(vye.class, vyeVar);
    }

    public static /* synthetic */ void n(vye vyeVar, String str) {
        vyeVar.zzd |= 8;
        vyeVar.zzh = str;
    }

    public static /* synthetic */ void o(vye vyeVar, String str) {
        str.getClass();
        vyeVar.zzd |= 2;
        vyeVar.zzf = str;
    }

    public static /* synthetic */ void p(vye vyeVar, int i) {
        vyeVar.zzd |= 16;
        vyeVar.zzi = i;
    }

    public static void q(vye vyeVar, int i) {
        vyeVar.zzg = j4c.e(i);
        vyeVar.zzd |= 4;
    }

    public static /* synthetic */ void r(vye vyeVar, int i) {
        vyeVar.zzd |= 1;
        vyeVar.zze = i;
    }

    public static cye s() {
        return (cye) zzb.f();
    }

    @Override // the
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", p6e.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new vye();
        }
        if (i2 == 4) {
            return new cye(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
