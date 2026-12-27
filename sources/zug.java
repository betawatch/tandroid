// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zug extends ydg {
    private static final zug zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        zug zugVar = new zug();
        zzb = zugVar;
        ydg.k(zug.class, zugVar);
    }

    public static /* synthetic */ void n(zug zugVar, String str) {
        zugVar.zzd |= 8;
        zugVar.zzh = str;
    }

    public static /* synthetic */ void o(zug zugVar, String str) {
        str.getClass();
        zugVar.zzd |= 2;
        zugVar.zzf = str;
    }

    public static /* synthetic */ void p(zug zugVar, int i) {
        zugVar.zzd |= 16;
        zugVar.zzi = i;
    }

    public static void q(zug zugVar, int i) {
        zugVar.zzg = kuf.c(i);
        zugVar.zzd |= 4;
    }

    public static /* synthetic */ void r(zug zugVar, int i) {
        zugVar.zzd |= 1;
        zugVar.zze = i;
    }

    public static gug s() {
        return (gug) zzb.f();
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", u2g.d, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zug();
        }
        if (i2 == 4) {
            return new gug(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
