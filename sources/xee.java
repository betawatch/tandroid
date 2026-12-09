// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xee extends j1f {
    private static final xee zzg;
    private static volatile z9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        xee xeeVar = new xee();
        zzg = xeeVar;
        j1f.g(xee.class, xeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new xee();
            case 2:
                return new vee(zzg);
            case 3:
                return new oaf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", xge.h, "zze", xge.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                z9f z9fVar2 = zzh;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (xee.class) {
                    z9f z9fVar3 = zzh;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzh = e1fVar;
                        z9fVar = e1fVar;
                    }
                }
                return z9fVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
            case 7:
                return null;
        }
    }
}
