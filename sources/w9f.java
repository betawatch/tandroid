// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w9f extends dse {
    private static final w9f zzb;

    static {
        w9f w9fVar = new w9f();
        zzb = w9fVar;
        dse.k(w9f.class, w9fVar);
    }

    public static w9f n() {
        return zzb;
    }

    @Override // dse
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v0f(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new w9f();
        }
        if (i2 == 4) {
            return new efe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
