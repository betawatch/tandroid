// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class x0f extends lce {
    private static final x0f zzb;
    private int zzd;
    private int zze;

    static {
        x0f x0fVar = new x0f();
        zzb = x0fVar;
        lce.k(x0f.class, x0fVar);
    }

    public static x0f n() {
        return zzb;
    }

    @Override // lce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dle(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", g1e.i});
        }
        if (i2 == 3) {
            return new x0f();
        }
        if (i2 == 4) {
            return new mzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
