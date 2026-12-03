// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wjf extends dqf {
    private static final wjf zzb;
    private int zzd;
    private long zze;
    private jqf zzf;
    private jqf zzg;

    static {
        wjf wjfVar = new wjf();
        zzb = wjfVar;
        dqf.e(wjf.class, wjfVar);
    }

    public wjf() {
        hrf hrfVar = hrf.d;
        this.zzf = hrfVar;
        this.zzg = hrfVar;
    }

    @Override // dqf
    public final Object h(int i, dqf dqfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new asf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new wjf();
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
