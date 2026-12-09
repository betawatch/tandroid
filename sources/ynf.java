// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ynf extends qsf {
    private static final ynf zzb;
    private int zzd;
    private String zze = "";
    private ysf zzf;
    private ysf zzg;
    private boolean zzh;

    static {
        ynf ynfVar = new ynf();
        zzb = ynfVar;
        qsf.e(ynf.class, ynfVar);
    }

    public ynf() {
        muf mufVar = muf.d;
        this.zzf = mufVar;
        this.zzg = mufVar;
    }

    @Override // qsf
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new nuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", alf.class, "zzg", dkf.class, "zzh"});
        }
        if (i2 == 3) {
            return new ynf();
        }
        if (i2 == 4) {
            return new rmf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
