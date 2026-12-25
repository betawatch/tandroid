// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zvf extends y5g {
    private static final zvf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zvf zvfVar = new zvf();
        zzb = zvfVar;
        y5g.e(zvf.class, zvfVar);
    }

    public static xvf l() {
        return (xvf) zzb.j();
    }

    public static /* synthetic */ void m(zvf zvfVar, int i) {
        zvfVar.zzd |= 2;
        zvfVar.zzf = i;
    }

    public static /* synthetic */ void n(zvf zvfVar, int i) {
        zvfVar.zze = i - 1;
        zvfVar.zzd |= 1;
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new v7g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", f6g.y, "zzf"});
        }
        if (i2 == 3) {
            return new zvf();
        }
        if (i2 == 4) {
            return new xvf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
