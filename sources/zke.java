// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zke extends p6f {
    private static final zke zzh;
    private static volatile fff zzi;
    private int zzc;
    private gke zzd;
    private int zze;
    private qke zzf;
    private fke zzg;

    static {
        zke zkeVar = new zke();
        zzh = zkeVar;
        p6f.g(zke.class, zkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new zke();
            case 2:
                return new dke(zzh);
            case 3:
                return new uff(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                fff fffVar2 = zzi;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (zke.class) {
                    fff fffVar3 = zzi;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzi = k6fVar;
                        fffVar = k6fVar;
                    }
                }
                return fffVar;
            case 6:
                return (byte) 1;
            default:
                hed.b();
            case 7:
                return null;
        }
    }
}
