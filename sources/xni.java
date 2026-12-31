// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xni extends asi {
    private static final xni zzb;
    private int zzd;
    private int zze;
    private isi zzf;
    private isi zzg;
    private int zzh;

    static {
        xni xniVar = new xni();
        zzb = xniVar;
        asi.e(xni.class, xniVar);
    }

    public xni() {
        wti wtiVar = wti.d;
        this.zzf = wtiVar;
        this.zzg = wtiVar;
    }

    @Override // asi
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", yj2.y, "zzf", dmi.class, "zzg", dmi.class, "zzh"});
        }
        if (i2 == 3) {
            return new xni();
        }
        if (i2 == 4) {
            return new bmi(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
