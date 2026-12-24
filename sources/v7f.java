// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class v7f extends gle {
    private static final v7f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private n4f zzg;
    private z4f zzh;

    static {
        v7f v7fVar = new v7f();
        zzb = v7fVar;
        gle.k(v7f.class, v7fVar);
    }

    public static /* synthetic */ void n(v7f v7fVar, h0f h0fVar) {
        v7fVar.zzf = h0fVar;
        v7fVar.zze = 2;
    }

    public static /* synthetic */ void o(v7f v7fVar, h1f h1fVar) {
        v7fVar.zzf = h1fVar;
        v7fVar.zze = 3;
    }

    public static /* synthetic */ void p(v7f v7fVar, x2f x2fVar) {
        x2fVar.getClass();
        v7fVar.zzf = x2fVar;
        v7fVar.zze = 7;
    }

    public static /* synthetic */ void q(v7f v7fVar, n4f n4fVar) {
        n4fVar.getClass();
        v7fVar.zzg = n4fVar;
        v7fVar.zzd |= 1;
    }

    public static /* synthetic */ void r(v7f v7fVar, b9f b9fVar) {
        v7fVar.zzf = b9fVar;
        v7fVar.zze = 8;
    }

    public static /* synthetic */ void s(v7f v7fVar, q9f q9fVar) {
        v7fVar.zzf = q9fVar;
        v7fVar.zze = 4;
    }

    public static n7f t() {
        return (n7f) zzb.f();
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", h0f.class, h1f.class, q9f.class, x3f.class, "zzh", x2f.class, b9f.class});
        }
        if (i2 == 3) {
            return new v7f();
        }
        if (i2 == 4) {
            return new n7f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
