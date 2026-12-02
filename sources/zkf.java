// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
