// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzg extends ydg {
    private static final zzg zzb;
    private int zzd;
    private weg zze = jmg.e;
    private String zzf = "";
    private boolean zzg;

    static {
        zzg zzgVar = new zzg();
        zzb = zzgVar;
        ydg.k(zzg.class, zzgVar);
    }

    public static /* synthetic */ void n(zzg zzgVar, boolean z) {
        zzgVar.zzd |= 2;
        zzgVar.zzg = z;
    }

    public static zzg o() {
        return zzb;
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", pzg.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzg();
        }
        if (i2 == 4) {
            return new zyg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
