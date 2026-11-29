// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w9e extends nve {
    private static final w9e zzh;
    private static volatile d4f zzi;
    private int zzc;
    private d9e zzd;
    private int zze;
    private n9e zzf;
    private c9e zzg;

    static {
        w9e w9eVar = new w9e();
        zzh = w9eVar;
        nve.g(w9e.class, w9eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new w9e();
            case 2:
                return new a9e(zzh);
            case 3:
                return new s4f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                d4f d4fVar2 = zzi;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (w9e.class) {
                    d4f d4fVar3 = zzi;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzi = iveVar;
                        d4fVar = iveVar;
                    }
                }
                return d4fVar;
            case 6:
                return (byte) 1;
            default:
                w3d.b();
            case 7:
                return null;
        }
    }
}
