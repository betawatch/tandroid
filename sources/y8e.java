// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y8e extends bve {
    private static final y8e zzj;
    private static volatile r3f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        y8e y8eVar = new y8e();
        zzj = y8eVar;
        bve.g(y8e.class, y8eVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new y8e();
            case 2:
                return new m8e(zzj);
            case 3:
                return new g4f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", oae.f, "zze", oae.e, "zzf", oae.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                r3f r3fVar2 = zzk;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (y8e.class) {
                    r3f r3fVar3 = zzk;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzk = wueVar;
                        r3fVar = wueVar;
                    }
                }
                return r3fVar;
            case 6:
                return (byte) 1;
            default:
                m6d.a();
            case 7:
                return null;
        }
    }
}
