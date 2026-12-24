// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class x2f extends gle {
    private static final x2f zzb;

    static {
        x2f x2fVar = new x2f();
        zzb = x2fVar;
        gle.k(x2f.class, x2fVar);
    }

    public static x2f n() {
        return zzb;
    }

    @Override // gle
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xte(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new x2f();
        }
        if (i2 == 4) {
            return new h8e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
