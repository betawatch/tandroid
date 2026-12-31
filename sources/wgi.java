// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wgi extends asi {
    private static final wgi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        wgi wgiVar = new wgi();
        zzb = wgiVar;
        asi.e(wgi.class, wgiVar);
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003᠌\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", fk7.s, "zzh"});
        }
        if (i2 == 3) {
            return new wgi();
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
