// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class w1e extends lde {
    private static final w1e zzb;
    private int zzd;
    private String zze = "";

    static {
        w1e w1eVar = new w1e();
        zzb = w1eVar;
        lde.k(w1e.class, w1eVar);
    }

    @Override // lde
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new dme(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new w1e();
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
