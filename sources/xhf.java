// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xhf extends xrf {
    private static final xhf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        xhf xhfVar = new xhf();
        zzb = xhfVar;
        xrf.e(xhf.class, xhfVar);
    }

    public static vhf l() {
        return (vhf) zzb.j();
    }

    public static /* synthetic */ void m(xhf xhfVar, int i) {
        xhfVar.zzd |= 2;
        xhfVar.zzf = i;
    }

    public static /* synthetic */ void n(xhf xhfVar, int i) {
        xhfVar.zze = i - 1;
        xhfVar.zzd |= 1;
    }

    @Override // xrf
    public final Object h(int i, xrf xrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new utf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", rif.y, "zzf"});
        }
        if (i2 == 3) {
            return new xhf();
        }
        if (i2 == 4) {
            return new vhf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
