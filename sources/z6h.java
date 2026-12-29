// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z6h extends ith {
    private static final z6h zzg;
    private static volatile x1i zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        z6h z6hVar = new z6h();
        zzg = z6hVar;
        ith.g(z6h.class, z6hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new z6h();
            case 2:
                return new x6h(zzg);
            case 3:
                return new n2i(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", z8h.h, "zze", z8h.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                x1i x1iVar2 = zzh;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (z6h.class) {
                    x1i x1iVar3 = zzh;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zzh = dthVar;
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
