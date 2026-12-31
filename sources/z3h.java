// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z3h extends ofh {
    private static final z3h zzb;
    private int zzd;
    private String zze = "";

    static {
        z3h z3hVar = new z3h();
        zzb = z3hVar;
        ofh.k(z3h.class, z3hVar);
    }

    @Override // ofh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new eoh(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new z3h();
        }
        if (i2 == 4) {
            return new q2h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
