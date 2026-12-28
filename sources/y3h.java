// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y3h extends oph {
    private static final y3h zzf;
    private static volatile eyh zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        y3h y3hVar = new y3h();
        zzf = y3hVar;
        oph.g(y3h.class, y3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new y3h();
            case 2:
                return new d3h(zzf);
            case 3:
                return new tyh(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                eyh eyhVar2 = zzg;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (y3h.class) {
                    eyh eyhVar3 = zzg;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzg = jphVar;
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
