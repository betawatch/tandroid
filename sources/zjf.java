// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zjf extends dpf {
    private static final zjf zzb;
    private int zzd;
    private lpf zze;
    private lpf zzf;
    private okf zzg;

    static {
        zjf zjfVar = new zjf();
        zzb = zjfVar;
        dpf.e(zjf.class, zjfVar);
    }

    public zjf() {
        zqf zqfVar = zqf.d;
        this.zze = zqfVar;
        this.zzf = zqfVar;
    }

    @Override // dpf
    public final Object h(int i, dpf dpfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new arf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", xkf.class, "zzf", lgf.class, "zzg"});
        }
        if (i2 == 3) {
            return new zjf();
        }
        if (i2 == 4) {
            return new ejf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
