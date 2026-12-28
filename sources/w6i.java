// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w6i extends vgi {
    private static final w6i zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        w6i w6iVar = new w6i();
        zzb = w6iVar;
        vgi.e(w6i.class, w6iVar);
    }

    public static u6i l() {
        return (u6i) zzb.j();
    }

    public static /* synthetic */ void m(w6i w6iVar, int i) {
        w6iVar.zzd |= 2;
        w6iVar.zzf = i;
    }

    public static /* synthetic */ void n(w6i w6iVar, int i) {
        w6iVar.zze = i - 1;
        w6iVar.zzd |= 1;
    }

    @Override // vgi
    public final Object h(int i, vgi vgiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new sii(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", chi.y, "zzf"});
        }
        if (i2 == 3) {
            return new w6i();
        }
        if (i2 == 4) {
            return new u6i(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
