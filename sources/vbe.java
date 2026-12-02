// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vbe extends xxe {
    private static final vbe zzj;
    private static volatile m6f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        vbe vbeVar = new vbe();
        zzj = vbeVar;
        xxe.g(vbe.class, vbeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m6f] */
    @Override // xxe
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new vbe();
            case 2:
                return new jbe(zzj);
            case 3:
                return new b7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", lde.f, "zze", lde.e, "zzf", lde.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                m6f m6fVar2 = zzk;
                if (m6fVar2 != null) {
                    return m6fVar2;
                }
                synchronized (vbe.class) {
                    m6f m6fVar3 = zzk;
                    m6fVar = m6fVar3;
                    if (m6fVar3 == null) {
                        ?? sxeVar = new sxe();
                        zzk = sxeVar;
                        m6fVar = sxeVar;
                    }
                }
                return m6fVar;
            case 6:
                return (byte) 1;
            default:
                u5d.b();
            case 7:
                return null;
        }
    }
}
