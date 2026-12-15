// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wnf extends buf {
    private static final wnf zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        wnf wnfVar = new wnf();
        zzb = wnfVar;
        buf.e(wnf.class, wnfVar);
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            oef oefVar = oef.w;
            return new yvf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", oefVar, "zzj", oefVar, "zzk"});
        }
        if (i2 == 3) {
            return new wnf();
        }
        if (i2 == 4) {
            return new boe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
