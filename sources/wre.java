// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wre extends odf {
    private static final wre zzh;
    private static volatile dmf zzi;
    private int zzc;
    private dre zzd;
    private int zze;
    private nre zzf;
    private cre zzg;

    static {
        wre wreVar = new wre();
        zzh = wreVar;
        odf.g(wre.class, wreVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [dmf, java.lang.Object] */
    @Override // odf
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new wre();
            case 2:
                return new are(zzh);
            case 3:
                return new smf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                dmf dmfVar2 = zzi;
                if (dmfVar2 != null) {
                    return dmfVar2;
                }
                synchronized (wre.class) {
                    dmf dmfVar3 = zzi;
                    dmfVar = dmfVar3;
                    if (dmfVar3 == null) {
                        ?? jdfVar = new jdf();
                        zzi = jdfVar;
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
}
