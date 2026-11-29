// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vff extends umf {
    private static final vff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private eff zzg;

    static {
        vff vffVar = new vff();
        zzb = vffVar;
        umf.e(vff.class, vffVar);
    }

    @Override // umf
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vff();
        }
        if (i2 == 4) {
            return new vge(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
