// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wcg extends hzg {
    private static final p0h zzd = new boe((byte) 3);
    private static final wcg zze;
    private static volatile x7h zzf;
    private t0h zzc = hzg.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [boe, p0h] */
    static {
        wcg wcgVar = new wcg();
        zze = wcgVar;
        hzg.g(wcg.class, wcgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new wcg();
            case 2:
                return new vcg(zze);
            case 3:
                return new m8h(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", xeg.h});
            case 4:
                return zze;
            case 5:
                x7h x7hVar2 = zzf;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (wcg.class) {
                    x7h x7hVar3 = zzf;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzf = czgVar;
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
