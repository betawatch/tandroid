// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wof extends buf {
    private static final wof zzb;
    private int zzd;
    private juf zze;
    private juf zzf;
    private lpf zzg;

    static {
        wof wofVar = new wof();
        zzb = wofVar;
        buf.e(wof.class, wofVar);
    }

    public wof() {
        xvf xvfVar = xvf.d;
        this.zze = xvfVar;
        this.zzf = xvfVar;
    }

    @Override // buf
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new yvf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", upf.class, "zzf", ilf.class, "zzg"});
        }
        if (i2 == 3) {
            return new wof();
        }
        if (i2 == 4) {
            return new bof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
