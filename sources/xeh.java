// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xeh extends w0i {
    private static final xeh zzj;
    private static volatile m9i zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        xeh xehVar = new xeh();
        zzj = xehVar;
        w0i.g(xeh.class, xehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new xeh();
            case 2:
                return new leh(zzj);
            case 3:
                return new bai(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", ngh.f, "zze", ngh.e, "zzf", ngh.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                m9i m9iVar2 = zzk;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (xeh.class) {
                    m9i m9iVar3 = zzk;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzk = r0iVar;
                        m9iVar = r0iVar;
                    }
                }
                return m9iVar;
            case 6:
                return (byte) 1;
            default:
                scg.a();
            case 7:
                return null;
        }
    }
}
