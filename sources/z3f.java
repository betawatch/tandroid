// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z3f extends xhe {
    private static final z3f zzb;
    private int zzd;
    private vie zze = jqe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        z3f z3fVar = new z3f();
        zzb = z3fVar;
        xhe.k(z3f.class, z3fVar);
    }

    public static /* synthetic */ void n(z3f z3fVar, boolean z) {
        z3fVar.zzd |= 2;
        z3fVar.zzg = z;
    }

    public static z3f o() {
        return zzb;
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", p3f.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new z3f();
        }
        if (i2 == 4) {
            return new z2f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
