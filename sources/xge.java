// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xge extends h3f {
    private static final xge zzd;
    private static volatile xbf zze;
    private e5f zzc = ocf.d;

    static {
        xge xgeVar = new xge();
        zzd = xgeVar;
        h3f.g(xge.class, xgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new xge();
            case 2:
                return new uge(zzd);
            case 3:
                return new mcf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", phe.class});
            case 4:
                return zzd;
            case 5:
                xbf xbfVar2 = zze;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (xge.class) {
                    xbf xbfVar3 = zze;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zze = c3fVar;
                        xbfVar = c3fVar;
                    }
                }
                return xbfVar;
            case 6:
                return (byte) 1;
            default:
                bbd.b();
            case 7:
                return null;
        }
    }
}
