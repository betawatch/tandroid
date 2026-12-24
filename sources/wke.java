// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wke extends p6f {
    private static final wke zzj;
    private static volatile fff zzk;
    private int zzc;
    private long zze;
    private cke zzf;
    private pke zzh;
    private eke zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        wke wkeVar = new wke();
        zzj = wkeVar;
        p6f.g(wke.class, wkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new wke();
            case 2:
                return new dke(zzj);
            case 3:
                return new uff(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                fff fffVar2 = zzk;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (wke.class) {
                    fff fffVar3 = zzk;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzk = k6fVar;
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
