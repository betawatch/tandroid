// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xke extends p6f {
    private static final xke zzf;
    private static volatile fff zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        xke xkeVar = new xke();
        zzf = xkeVar;
        p6f.g(xke.class, xkeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [fff, java.lang.Object] */
    @Override // p6f
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new xke();
            case 2:
                return new dke(zzf);
            case 3:
                return new uff(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                fff fffVar2 = zzg;
                if (fffVar2 != null) {
                    return fffVar2;
                }
                synchronized (xke.class) {
                    fff fffVar3 = zzg;
                    fffVar = fffVar3;
                    if (fffVar3 == null) {
                        ?? k6fVar = new k6f();
                        zzg = k6fVar;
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
