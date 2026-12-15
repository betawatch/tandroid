// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class x6f extends xhe {
    private static final x6f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        x6f x6fVar = new x6f();
        zzb = x6fVar;
        xhe.k(x6f.class, x6fVar);
    }

    public static /* synthetic */ void n(x6f x6fVar, boolean z) {
        x6fVar.zzd |= 8;
        x6fVar.zzh = z;
    }

    public static /* synthetic */ void o(x6f x6fVar, int i) {
        x6fVar.zzd |= 16;
        x6fVar.zzi = i;
    }

    public static /* synthetic */ void p(x6f x6fVar, long j) {
        x6fVar.zzd |= 4;
        x6fVar.zzg = j;
    }

    public static /* synthetic */ void q(x6f x6fVar) {
        x6fVar.zzd |= 2;
        x6fVar.zzf = true;
    }

    public static p6f r() {
        return (p6f) zzb.f();
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new x6f();
        }
        if (i2 == 4) {
            return new p6f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
