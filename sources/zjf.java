// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zjf extends dqf {
    private static final zjf zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        zjf zjfVar = new zjf();
        zzb = zjfVar;
        dqf.e(zjf.class, zjfVar);
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            raf rafVar = raf.w;
            return new asf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", rafVar, "zzj", rafVar, "zzk"});
        }
        if (i2 == 3) {
            return new zjf();
        }
        if (i2 == 4) {
            return new dke(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
