// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class y0f extends mce {
    private static final y0f zzb;
    private int zzd;
    private int zze;

    static {
        y0f y0fVar = new y0f();
        zzb = y0fVar;
        mce.k(y0f.class, y0fVar);
    }

    public static y0f n() {
        return zzb;
    }

    @Override // mce
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ele(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", h1e.i});
        }
        if (i2 == 3) {
            return new y0f();
        }
        if (i2 == 4) {
            return new nzd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
