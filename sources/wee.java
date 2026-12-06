// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wee extends p0f {
    private static final wee zzf;
    private static volatile f9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        wee weeVar = new wee();
        zzf = weeVar;
        p0f.g(wee.class, weeVar);
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [f9f, java.lang.Object] */
    @Override // p0f
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new wee();
            case 2:
                return new cee(zzf);
            case 3:
                return new u9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                f9f f9fVar2 = zzg;
                if (f9fVar2 != null) {
                    return f9fVar2;
                }
                synchronized (wee.class) {
                    f9f f9fVar3 = zzg;
                    f9fVar = f9fVar3;
                    if (f9fVar3 == null) {
                        ?? k0fVar = new k0f();
                        zzg = k0fVar;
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
