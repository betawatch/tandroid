// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z3f extends jhe {
    private static final z3f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private r0f zzg;
    private d1f zzh;

    static {
        z3f z3fVar = new z3f();
        zzb = z3fVar;
        jhe.k(z3f.class, z3fVar);
    }

    public static /* synthetic */ void n(z3f z3fVar, lwe lweVar) {
        z3fVar.zzf = lweVar;
        z3fVar.zze = 2;
    }

    public static /* synthetic */ void o(z3f z3fVar, lxe lxeVar) {
        z3fVar.zzf = lxeVar;
        z3fVar.zze = 3;
    }

    public static /* synthetic */ void p(z3f z3fVar, bze bzeVar) {
        bzeVar.getClass();
        z3fVar.zzf = bzeVar;
        z3fVar.zze = 7;
    }

    public static /* synthetic */ void q(z3f z3fVar, r0f r0fVar) {
        r0fVar.getClass();
        z3fVar.zzg = r0fVar;
        z3fVar.zzd |= 1;
    }

    public static /* synthetic */ void r(z3f z3fVar, f5f f5fVar) {
        z3fVar.zzf = f5fVar;
        z3fVar.zze = 8;
    }

    public static /* synthetic */ void s(z3f z3fVar, u5f u5fVar) {
        z3fVar.zzf = u5fVar;
        z3fVar.zze = 4;
    }

    public static r3f t() {
        return (r3f) zzb.f();
    }

    @Override // jhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new bqe(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", lwe.class, lxe.class, u5f.class, b0f.class, "zzh", bze.class, f5f.class});
        }
        if (i2 == 3) {
            return new z3f();
        }
        if (i2 == 4) {
            return new r3f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
