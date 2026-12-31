// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yeh extends w0i {
    private static final yeh zzj;
    private static volatile m9i zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        yeh yehVar = new yeh();
        zzj = yehVar;
        w0i.g(yeh.class, yehVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new yeh();
            case 2:
                return new leh(zzj);
            case 3:
                return new bai(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                m9i m9iVar2 = zzk;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (yeh.class) {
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
