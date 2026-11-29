// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vve extends dae {
    private static final vve zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        vve vveVar = new vve();
        zzb = vveVar;
        dae.k(vve.class, vveVar);
    }

    @Override // dae
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new vie(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", yyd.h, "zzf"});
        }
        if (i2 == 3) {
            return new vve();
        }
        if (i2 == 4) {
            return new exd(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
