// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yre extends odf {
    private static final yre zzi;
    private static volatile dmf zzj;
    private int zzc;
    private fre zzd;
    private tre zze;
    private pre zzf;
    private int zzg;
    private boolean zzh;

    static {
        yre yreVar = new yre();
        zzi = yreVar;
        odf.g(yre.class, yreVar);
    }

    public static xre k() {
        return (xre) ((kdf) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new yre();
            case 2:
                return new xre(zzi);
            case 3:
                return new smf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                dmf dmfVar2 = zzj;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (yre.class) {
                    dmf dmfVar3 = zzj;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzj = jdfVar;
                        dmfVar = jdfVar;
                    }
                }
                return dmfVar;
            case 6:
                return (byte) 1;
            default:
                hpd.a();
            case 7:
                return null;
        }
    }

    public final void j(pre preVar) {
        this.zzf = preVar;
        this.zzc |= 4;
    }
}
