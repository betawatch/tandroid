// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x2h extends ydg {
    private static final x2h zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        x2h x2hVar = new x2h();
        zzb = x2hVar;
        ydg.k(x2h.class, x2hVar);
    }

    public static /* synthetic */ void n(x2h x2hVar, boolean z) {
        x2hVar.zzd |= 8;
        x2hVar.zzh = z;
    }

    public static /* synthetic */ void o(x2h x2hVar) {
        x2hVar.zzd |= 16;
        x2hVar.zzi = 0;
    }

    public static /* synthetic */ void p(x2h x2hVar, long j) {
        x2hVar.zzd |= 4;
        x2hVar.zzg = j;
    }

    public static /* synthetic */ void q(x2h x2hVar) {
        x2hVar.zzd |= 2;
        x2hVar.zzf = true;
    }

    public static p2h r() {
        return (p2h) zzb.f();
    }

    @Override // ydg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pmg(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new x2h();
        }
        if (i2 == 4) {
            return new p2h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
