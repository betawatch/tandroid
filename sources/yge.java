// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yge extends t2f {
    private static final yge zzi;
    private static volatile jbf zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        yge ygeVar = new yge();
        zzi = ygeVar;
        t2f.g(yge.class, ygeVar);
    }

    public static xge j() {
        return (xge) ((p2f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, jbf] */
    @Override // t2f
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new yge();
            case 2:
                return new xge(zzi);
            case 3:
                return new ybf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", iie.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                jbf jbfVar2 = zzj;
                if (jbfVar2 != null) {
                    return jbfVar2;
                }
                synchronized (yge.class) {
                    jbf jbfVar3 = zzj;
                    jbfVar = jbfVar3;
                    if (jbfVar3 == null) {
                        ?? o2fVar = new o2f();
                        zzj = o2fVar;
                        jbfVar = o2fVar;
                    }
                }
                return jbfVar;
            case 6:
                return (byte) 1;
            default:
                oad.b();
            case 7:
                return null;
        }
    }

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
