// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vee extends l0f {
    private static final vee zzi;
    private static volatile a9f zzj;
    private int zzc;
    private cee zzd;
    private qee zze;
    private mee zzf;
    private int zzg;
    private boolean zzh;

    static {
        vee veeVar = new vee();
        zzi = veeVar;
        l0f.g(vee.class, veeVar);
    }

    public static uee k() {
        return (uee) ((h0f) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new vee();
            case 2:
                return new uee(zzi);
            case 3:
                return new p9f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                a9f a9fVar2 = zzj;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (vee.class) {
                    a9f a9fVar3 = zzj;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzj = g0fVar;
                        a9fVar = g0fVar;
                    }
                }
                return a9fVar;
            case 6:
                return (byte) 1;
            default:
                b8d.b();
            case 7:
                return null;
        }
    }

    public final void j(mee meeVar) {
        this.zzf = meeVar;
        this.zzc |= 4;
    }
}
