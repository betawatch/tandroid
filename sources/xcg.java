// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xcg extends hzg {
    private static final xcg zzg;
    private static volatile x7h zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        xcg xcgVar = new xcg();
        zzg = xcgVar;
        hzg.g(xcg.class, xcgVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x7h] */
    @Override // hzg
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new xcg();
            case 2:
                return new vcg(zzg);
            case 3:
                return new m8h(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", xeg.h, "zze", xeg.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                x7h x7hVar2 = zzh;
                if (x7hVar2 != null) {
                    return x7hVar2;
                }
                synchronized (xcg.class) {
                    x7h x7hVar3 = zzh;
                    x7hVar = x7hVar3;
                    if (x7hVar3 == null) {
                        ?? czgVar = new czg();
                        zzh = czgVar;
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
