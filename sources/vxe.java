// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vxe extends the {
    private static final vxe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        vxe vxeVar = new vxe();
        zzb = vxeVar;
        the.k(vxe.class, vxeVar);
    }

    public static void o(vxe vxeVar, tze tzeVar) {
        vxeVar.zzh = tzeVar.a;
        vxeVar.zzd |= 2;
    }

    public static /* synthetic */ void p(vxe vxeVar, v3f v3fVar) {
        vxeVar.zzf = v3fVar;
        vxeVar.zze = 4;
    }

    public static /* synthetic */ void q(vxe vxeVar, t6f t6fVar) {
        vxeVar.zzf = t6fVar;
        vxeVar.zze = 3;
    }

    public static /* synthetic */ void r(vxe vxeVar, int i) {
        vxeVar.zzg = i - 1;
        vxeVar.zzd |= 1;
    }

    public static dxe s() {
        return (dxe) zzb.f();
    }

    @Override // the
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new lqe(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", p6e.c, b2f.class, t6f.class, v3f.class, "zzh", p6e.e});
        }
        if (i2 == 3) {
            return new vxe();
        }
        if (i2 == 4) {
            return new dxe(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final v3f n() {
        return this.zze == 4 ? (v3f) this.zzf : v3f.o();
    }
}
