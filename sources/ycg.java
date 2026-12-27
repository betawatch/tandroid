// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ycg extends hzg {
    private static final ycg zzd;
    private static volatile x7h zze;
    private e1h zzc = o8h.d;

    static {
        ycg ycgVar = new ycg();
        zzd = ycgVar;
        hzg.g(ycg.class, ycgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new ycg();
            case 2:
                return new vcg(zzd);
            case 3:
                return new m8h(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", qdg.class});
            case 4:
                return zzd;
            case 5:
                x7h x7hVar2 = zze;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (ycg.class) {
                    x7h x7hVar3 = zze;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zze = czgVar;
                        x7hVar = czgVar;
                    }
                }
                return x7hVar;
            case 6:
                return (byte) 1;
            default:
                yaf.a();
            case 7:
                return null;
        }
    }
}
