// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w3h extends oph {
    private static final w3h zzj;
    private static volatile eyh zzk;
    private int zzc;
    private long zze;
    private c3h zzf;
    private p3h zzh;
    private e3h zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        w3h w3hVar = new w3h();
        zzj = w3hVar;
        oph.g(w3h.class, w3hVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new w3h();
            case 2:
                return new d3h(zzj);
            case 3:
                return new tyh(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                eyh eyhVar2 = zzk;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (w3h.class) {
                    eyh eyhVar3 = zzk;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzk = jphVar;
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
