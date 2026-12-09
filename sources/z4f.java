// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z4f extends yfe {
    private static final z4f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        z4f z4fVar = new z4f();
        zzb = z4fVar;
        yfe.k(z4f.class, z4fVar);
    }

    public static /* synthetic */ void n(z4f z4fVar, boolean z) {
        z4fVar.zzd |= 8;
        z4fVar.zzh = z;
    }

    public static /* synthetic */ void o(z4f z4fVar, int i) {
        z4fVar.zzd |= 16;
        z4fVar.zzi = i;
    }

    public static /* synthetic */ void p(z4f z4fVar, long j) {
        z4fVar.zzd |= 4;
        z4fVar.zzg = j;
    }

    public static /* synthetic */ void q(z4f z4fVar) {
        z4fVar.zzd |= 2;
        z4fVar.zzf = true;
    }

    public static r4f r() {
        return (r4f) zzb.f();
    }

    @Override // yfe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qoe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new z4f();
        }
        if (i2 == 4) {
            return new r4f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
