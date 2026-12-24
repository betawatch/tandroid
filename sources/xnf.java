// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xnf extends xxf {
    private static final xnf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        xnf xnfVar = new xnf();
        zzb = xnfVar;
        xxf.e(xnf.class, xnfVar);
    }

    public static vnf l() {
        return (vnf) zzb.j();
    }

    public static /* synthetic */ void m(xnf xnfVar, int i) {
        xnfVar.zzd |= 2;
        xnfVar.zzf = i;
    }

    public static /* synthetic */ void n(xnf xnfVar, int i) {
        xnfVar.zze = i - 1;
        xnfVar.zzd |= 1;
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", rof.y, "zzf"});
        }
        if (i2 == 3) {
            return new xnf();
        }
        if (i2 == 4) {
            return new vnf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
