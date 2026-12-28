// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z3h extends oph {
    private static final z3h zzh;
    private static volatile eyh zzi;
    private int zzc;
    private g3h zzd;
    private int zze;
    private q3h zzf;
    private f3h zzg;

    static {
        z3h z3hVar = new z3h();
        zzh = z3hVar;
        oph.g(z3h.class, z3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new z3h();
            case 2:
                return new d3h(zzh);
            case 3:
                return new tyh(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                eyh eyhVar2 = zzi;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (z3h.class) {
                    eyh eyhVar3 = zzi;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzi = jphVar;
                        eyhVar = jphVar;
                    }
                }
                return eyhVar;
            case 6:
                return (byte) 1;
            default:
                i1g.a();
            case 7:
                return null;
        }
    }
}
