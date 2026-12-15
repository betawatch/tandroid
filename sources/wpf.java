// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wpf extends puf {
    private static final wpf zzb;
    private int zzd;
    private String zze = "";
    private xuf zzf;
    private xuf zzg;
    private boolean zzh;

    static {
        wpf wpfVar = new wpf();
        zzb = wpfVar;
        puf.e(wpf.class, wpfVar);
    }

    public wpf() {
        lwf lwfVar = lwf.d;
        this.zzf = lwfVar;
        this.zzg = lwfVar;
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", ymf.class, "zzg", bmf.class, "zzh"});
        }
        if (i2 == 3) {
            return new wpf();
        }
        if (i2 == 4) {
            return new pof(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
