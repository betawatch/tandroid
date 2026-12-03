// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zkf extends dqf {
    private static final zkf zzb;
    private int zzd;
    private lqf zze;
    private lqf zzf;
    private olf zzg;

    static {
        zkf zkfVar = new zkf();
        zzb = zkfVar;
        dqf.e(zkf.class, zkfVar);
    }

    public zkf() {
        zrf zrfVar = zrf.d;
        this.zze = zrfVar;
        this.zzf = zrfVar;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", xlf.class, "zzf", lhf.class, "zzg"});
        }
        if (i2 == 3) {
            return new zkf();
        }
        if (i2 == 4) {
            return new ekf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
