// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zye extends ffe {
    private static final zye zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        zye zyeVar = new zye();
        zzb = zyeVar;
        ffe.k(zye.class, zyeVar);
    }

    @Override // ffe
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xne(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zye();
        }
        if (i2 == 4) {
            return new h2e(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
