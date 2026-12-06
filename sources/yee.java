// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yee extends p0f {
    private static final yee zzh;
    private static volatile f9f zzi;
    private int zzc;
    private fee zzd;
    private int zze;
    private pee zzf;
    private eee zzg;

    static {
        yee yeeVar = new yee();
        zzh = yeeVar;
        p0f.g(yee.class, yeeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new yee();
            case 2:
                return new cee(zzh);
            case 3:
                return new u9f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                f9f f9fVar2 = zzi;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (yee.class) {
                    f9f f9fVar3 = zzi;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzi = k0fVar;
                        f9fVar = k0fVar;
                    }
                }
                return f9fVar;
            case 6:
                return (byte) 1;
            default:
                i8d.b();
            case 7:
                return null;
        }
    }
}
