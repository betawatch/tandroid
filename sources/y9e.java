// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y9e extends nve {
    private static final y9e zzi;
    private static volatile d4f zzj;
    private int zzc;
    private f9e zzd;
    private t9e zze;
    private p9e zzf;
    private int zzg;
    private boolean zzh;

    static {
        y9e y9eVar = new y9e();
        zzi = y9eVar;
        nve.g(y9e.class, y9eVar);
    }

    public static x9e k() {
        return (x9e) ((jve) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [d4f, java.lang.Object] */
    @Override // nve
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new y9e();
            case 2:
                return new x9e(zzi);
            case 3:
                return new s4f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                d4f d4fVar2 = zzj;
                if (d4fVar2 != null) {
                    return d4fVar2;
                }
                synchronized (y9e.class) {
                    d4f d4fVar3 = zzj;
                    d4fVar = d4fVar3;
                    if (d4fVar3 == null) {
                        ?? iveVar = new ive();
                        zzj = iveVar;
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

    public final void j(p9e p9eVar) {
        this.zzf = p9eVar;
        this.zzc |= 4;
    }
}
