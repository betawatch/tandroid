// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vge extends h3f {
    private static final o4f zzd = new wkd((byte) 2);
    private static final vge zze;
    private static volatile xbf zzf;
    private t4f zzc = h3f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [o4f, wkd] */
    static {
        vge vgeVar = new vge();
        zze = vgeVar;
        h3f.g(vge.class, vgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xbf] */
    @Override // h3f
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new vge();
            case 2:
                return new uge(zze);
            case 3:
                return new mcf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", wie.h});
            case 4:
                return zze;
            case 5:
                xbf xbfVar2 = zzf;
                if (xbfVar2 != null) {
                    return xbfVar2;
                }
                synchronized (vge.class) {
                    xbf xbfVar3 = zzf;
                    xbfVar = xbfVar3;
                    if (xbfVar3 == null) {
                        ?? c3fVar = new c3f();
                        zzf = c3fVar;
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
