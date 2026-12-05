// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zde extends l0f {
    private static final zde zzg;
    private static volatile a9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        zde zdeVar = new zde();
        zzg = zdeVar;
        l0f.g(zde.class, zdeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new zde();
            case 2:
                return new xde(zzg);
            case 3:
                return new p9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", zfe.h, "zze", zfe.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                a9f a9fVar2 = zzh;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (zde.class) {
                    a9f a9fVar3 = zzh;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzh = g0fVar;
                        a9fVar = g0fVar;
                    }
                }
                return a9fVar;
            case 6:
                return (byte) 1;
            default:
                b8d.b();
            case 7:
                return null;
        }
    }
}
