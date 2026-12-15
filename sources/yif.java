// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yif extends puf {
    private static final yif zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private xuf zzi;
    private xuf zzj;
    private String zzk;

    static {
        yif yifVar = new yif();
        zzb = yifVar;
        puf.e(yif.class, yifVar);
    }

    public yif() {
        lwf lwfVar = lwf.d;
        this.zzi = lwfVar;
        this.zzj = lwfVar;
        this.zzk = "";
    }

    @Override // puf
    public final Object h(int i, puf pufVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mwf(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", kn7.h, "zzf", "zzg", bm2.r, "zzh", "zzi", rof.class, "zzj", rof.class, "zzk"});
        }
        if (i2 == 3) {
            return new yif();
        }
        if (i2 == 4) {
            return new poe(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
