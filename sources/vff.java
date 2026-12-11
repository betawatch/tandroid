// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vff extends isf {
    private static final msf zzb = new ypd();
    private static final vff zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private lsf zzh = jsf.d;

    static {
        vff vffVar = new vff();
        zzd = vffVar;
        isf.e(vff.class, vffVar);
    }

    @Override // isf
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new fuf(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ࠞ", new Object[]{"zze", "zzf", "zzg", "zzh", wcf.E});
        }
        if (i2 == 3) {
            return new vff();
        }
        if (i2 == 4) {
            return new ime(zzd);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
