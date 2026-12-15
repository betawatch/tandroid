// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vge extends f3f {
    private static final vge zzd;
    private static volatile vbf zze;
    private c5f zzc = mcf.d;

    static {
        vge vgeVar = new vge();
        zzd = vgeVar;
        f3f.g(vge.class, vgeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, vbf] */
    @Override // f3f
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new vge();
            case 2:
                return new sge(zzd);
            case 3:
                return new kcf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", nhe.class});
            case 4:
                return zzd;
            case 5:
                vbf vbfVar2 = zze;
                if (vbfVar2 != null) {
                    return vbfVar2;
                }
                synchronized (vge.class) {
                    vbf vbfVar3 = zze;
                    vbfVar = vbfVar3;
                    if (vbfVar3 == null) {
                        ?? a3fVar = new a3f();
                        zze = a3fVar;
                        vbfVar = a3fVar;
                    }
                }
                return vbfVar;
            case 6:
                return (byte) 1;
            default:
                zad.b();
            case 7:
                return null;
        }
    }
}
