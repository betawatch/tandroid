// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class w1f extends lde {
    private static final w1f zzb;
    private int zzd;
    private int zze;

    static {
        w1f w1fVar = new w1f();
        zzb = w1fVar;
        lde.k(w1f.class, w1fVar);
    }

    public static w1f n() {
        return zzb;
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", h2e.i});
        }
        if (i2 == 3) {
            return new w1f();
        }
        if (i2 == 4) {
            return new n0e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
