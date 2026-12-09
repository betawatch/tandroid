// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yee extends j1f {
    private static final yee zzd;
    private static volatile z9f zze;
    private g3f zzc = qaf.d;

    static {
        yee yeeVar = new yee();
        zzd = yeeVar;
        j1f.g(yee.class, yeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new yee();
            case 2:
                return new vee(zzd);
            case 3:
                return new oaf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", qfe.class});
            case 4:
                return zzd;
            case 5:
                z9f z9fVar2 = zze;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (yee.class) {
                    z9f z9fVar3 = zze;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zze = e1fVar;
                        z9fVar = e1fVar;
                    }
                }
                return z9fVar;
            case 6:
                return (byte) 1;
            default:
                c9d.b();
            case 7:
                return null;
        }
    }
}
