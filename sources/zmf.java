// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zmf extends qsf {
    private static final zmf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zmf zmfVar = new zmf();
        zzb = zmfVar;
        qsf.e(zmf.class, zmfVar);
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", kjf.w, "zzg"});
        }
        if (i2 == 3) {
            return new zmf();
        }
        if (i2 == 4) {
            return new rmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
