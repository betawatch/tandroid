// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vrf extends xxf {
    private static final vrf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        vrf vrfVar = new vrf();
        zzb = vrfVar;
        xxf.e(vrf.class, vrfVar);
    }

    @Override // xxf
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vrf();
        }
        if (i2 == 4) {
            return new xre(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
