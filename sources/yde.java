// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yde extends l0f {
    private static final s1f zzd = new yhd((byte) 2);
    private static final yde zze;
    private static volatile a9f zzf;
    private x1f zzc = l0f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [s1f, yhd] */
    static {
        yde ydeVar = new yde();
        zze = ydeVar;
        l0f.g(yde.class, ydeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new yde();
            case 2:
                return new xde(zze);
            case 3:
                return new p9f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", zfe.h});
            case 4:
                return zze;
            case 5:
                a9f a9fVar2 = zzf;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (yde.class) {
                    a9f a9fVar3 = zzf;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzf = g0fVar;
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
