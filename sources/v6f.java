// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class v6f extends vhe {
    private static final v6f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        v6f v6fVar = new v6f();
        zzb = v6fVar;
        vhe.k(v6f.class, v6fVar);
    }

    public static /* synthetic */ void n(v6f v6fVar, boolean z) {
        v6fVar.zzd |= 8;
        v6fVar.zzh = z;
    }

    public static /* synthetic */ void o(v6f v6fVar, int i) {
        v6fVar.zzd |= 16;
        v6fVar.zzi = i;
    }

    public static /* synthetic */ void p(v6f v6fVar, long j) {
        v6fVar.zzd |= 4;
        v6fVar.zzg = j;
    }

    public static /* synthetic */ void q(v6f v6fVar) {
        v6fVar.zzd |= 2;
        v6fVar.zzf = true;
    }

    public static n6f r() {
        return (n6f) zzb.f();
    }

    @Override // vhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new v6f();
        }
        if (i2 == 4) {
            return new n6f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
