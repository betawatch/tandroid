// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zxe extends xhe {
    private static final zxe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        zxe zxeVar = new zxe();
        zzb = zxeVar;
        xhe.k(zxe.class, zxeVar);
    }

    public static void o(zxe zxeVar, xze xzeVar) {
        zxeVar.zzh = xzeVar.a;
        zxeVar.zzd |= 2;
    }

    public static /* synthetic */ void p(zxe zxeVar, z3f z3fVar) {
        zxeVar.zzf = z3fVar;
        zxeVar.zze = 4;
    }

    public static /* synthetic */ void q(zxe zxeVar, x6f x6fVar) {
        zxeVar.zzf = x6fVar;
        zxeVar.zze = 3;
    }

    public static /* synthetic */ void r(zxe zxeVar, int i) {
        zxeVar.zzg = i - 1;
        zxeVar.zzd |= 1;
    }

    public static hxe s() {
        return (hxe) zzb.f();
    }

    @Override // xhe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new pqe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", t6e.c, f2f.class, x6f.class, z3f.class, "zzh", t6e.e});
        }
        if (i2 == 3) {
            return new zxe();
        }
        if (i2 == 4) {
            return new hxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final z3f n() {
        return this.zze == 4 ? (z3f) this.zzf : z3f.o();
    }
}
