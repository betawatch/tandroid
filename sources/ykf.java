// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ykf extends rrf {
    private static final ykf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        ykf ykfVar = new ykf();
        zzb = ykfVar;
        rrf.e(ykf.class, ykfVar);
    }

    @Override // rrf
    public final Object h(int i, rrf rrfVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new otf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", tj5.s, "zzf", "zzg", yrf.F});
        }
        if (i2 == 3) {
            return new ykf();
        }
        if (i2 == 4) {
            return new rle(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = rrfVar == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
