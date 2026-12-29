// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y6h extends ith {
    private static final quh zzd = new mif((byte) 3);
    private static final y6h zze;
    private static volatile x1i zzf;
    private vuh zzc = ith.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [mif, quh] */
    static {
        y6h y6hVar = new y6h();
        zze = y6hVar;
        ith.g(y6h.class, y6hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new y6h();
            case 2:
                return new x6h(zze);
            case 3:
                return new n2i(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", z8h.h});
            case 4:
                return zze;
            case 5:
                x1i x1iVar2 = zzf;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (y6h.class) {
                    x1i x1iVar3 = zzf;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zzf = dthVar;
                        x1iVar = dthVar;
                    }
                }
                return x1iVar;
            case 6:
                return (byte) 1;
            default:
                i3g.b();
            case 7:
                return null;
        }
    }
}
