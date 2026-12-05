// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class x2f extends afe {
    private static final x2f zzb;
    private int zzd;
    private cwe zze;
    private long zzf;

    static {
        x2f x2fVar = new x2f();
        zzb = x2fVar;
        afe.k(x2f.class, x2fVar);
    }

    public static /* synthetic */ void n(x2f x2fVar, cwe cweVar) {
        x2fVar.zze = cweVar;
        x2fVar.zzd |= 1;
    }

    public static /* synthetic */ void o(x2f x2fVar, long j) {
        x2fVar.zzd |= 2;
        x2fVar.zzf = j;
    }

    public static m2f p() {
        return (m2f) zzb.f();
    }

    @Override // afe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rne(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new x2f();
        }
        if (i2 == 4) {
            return new m2f(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
