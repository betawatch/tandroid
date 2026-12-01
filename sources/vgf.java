// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vgf extends dpf {
    private static final vgf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        vgf vgfVar = new vgf();
        zzb = vgfVar;
        dpf.e(vgf.class, vgfVar);
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new vgf();
        }
        if (i2 == 4) {
            return new eje(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
