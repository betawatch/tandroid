// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
