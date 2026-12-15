// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xxe extends vhe {
    private static final xxe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        xxe xxeVar = new xxe();
        zzb = xxeVar;
        vhe.k(xxe.class, xxeVar);
    }

    public static void o(xxe xxeVar, vze vzeVar) {
        xxeVar.zzh = vzeVar.a;
        xxeVar.zzd |= 2;
    }

    public static /* synthetic */ void p(xxe xxeVar, x3f x3fVar) {
        xxeVar.zzf = x3fVar;
        xxeVar.zze = 4;
    }

    public static /* synthetic */ void q(xxe xxeVar, v6f v6fVar) {
        xxeVar.zzf = v6fVar;
        xxeVar.zze = 3;
    }

    public static /* synthetic */ void r(xxe xxeVar, int i) {
        xxeVar.zzg = i - 1;
        xxeVar.zzd |= 1;
    }

    public static fxe s() {
        return (fxe) zzb.f();
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", r6e.c, d2f.class, v6f.class, x3f.class, "zzh", r6e.e});
        }
        if (i2 == 3) {
            return new xxe();
        }
        if (i2 == 4) {
            return new fxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final x3f n() {
        return this.zze == 4 ? (x3f) this.zzf : x3f.o();
    }
}
