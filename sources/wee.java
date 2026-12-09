// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wee extends j1f {
    private static final q2f zzd = new xid((byte) 2);
    private static final wee zze;
    private static volatile z9f zzf;
    private v2f zzc = j1f.i();

    /* JADX WARN: Type inference failed for: r0v0, types: [q2f, xid] */
    static {
        wee weeVar = new wee();
        zze = weeVar;
        j1f.g(wee.class, weeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, z9f] */
    @Override // j1f
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new wee();
            case 2:
                return new vee(zze);
            case 3:
                return new oaf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", xge.h});
            case 4:
                return zze;
            case 5:
                z9f z9fVar2 = zzf;
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                synchronized (wee.class) {
                    z9f z9fVar3 = zzf;
                    z9fVar = z9fVar3;
                    if (z9fVar3 == null) {
                        ?? e1fVar = new e1f();
                        zzf = e1fVar;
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
