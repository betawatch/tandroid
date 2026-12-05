// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zmf extends rrf {
    private static final zmf zzb;
    private int zzd;
    private String zze = "";
    private zrf zzf;
    private zrf zzg;
    private boolean zzh;

    static {
        zmf zmfVar = new zmf();
        zzb = zmfVar;
        rrf.e(zmf.class, zmfVar);
    }

    public zmf() {
        ntf ntfVar = ntf.d;
        this.zzf = ntfVar;
        this.zzg = ntfVar;
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", bkf.class, "zzg", ejf.class, "zzh"});
        }
        if (i2 == 3) {
            return new zmf();
        }
        if (i2 == 4) {
            return new slf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
