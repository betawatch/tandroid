// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vhf extends isf {
    private static final vhf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        vhf vhfVar = new vhf();
        zzb = vhfVar;
        isf.e(vhf.class, vhfVar);
    }

    public static thf l() {
        return (thf) zzb.j();
    }

    public static /* synthetic */ void m(vhf vhfVar, int i) {
        vhfVar.zzd |= 2;
        vhfVar.zzf = i;
    }

    public static /* synthetic */ void n(vhf vhfVar, int i) {
        vhfVar.zzd |= 4;
        vhfVar.zzg = i;
    }

    public static /* synthetic */ void o(vhf vhfVar, boolean z) {
        vhfVar.zzd |= 8;
        vhfVar.zzh = z;
    }

    public static /* synthetic */ void p(vhf vhfVar, int i) {
        vhfVar.zze = i - 1;
        vhfVar.zzd |= 1;
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", pl2.x, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new vhf();
        }
        if (i2 == 4) {
            return new thf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
