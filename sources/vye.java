// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vye extends afe {
    private static final vye zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        vye vyeVar = new vye();
        zzb = vyeVar;
        afe.k(vye.class, vyeVar);
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new vye();
        }
        if (i2 == 4) {
            return new c2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
