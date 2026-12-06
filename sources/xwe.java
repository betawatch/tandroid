// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xwe extends ffe {
    private static final xwe zzb;

    static {
        xwe xweVar = new xwe();
        zzb = xweVar;
        ffe.k(xwe.class, xweVar);
    }

    public static xwe n() {
        return zzb;
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new xwe();
        }
        if (i2 == 4) {
            return new h2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
