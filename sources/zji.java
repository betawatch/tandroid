// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zji extends asi {
    private static final zji zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private rli zzi;
    private int zzj;
    private boolean zzk;

    static {
        zji zjiVar = new zji();
        zzb = zjiVar;
        asi.e(zji.class, zjiVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", fk7.r, "zzg", rfi.r, "zzh", hsi.n, "zzi", "zzj", qci.s, "zzk"});
        }
        if (i2 == 3) {
            return new zji();
        }
        if (i2 == 4) {
            return new fmh(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
