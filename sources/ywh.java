// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ywh extends a8h {
    private static final ywh zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ywh ywhVar = new ywh();
        zzb = ywhVar;
        a8h.k(ywh.class, ywhVar);
    }

    public static /* synthetic */ void n(ywh ywhVar, boolean z) {
        ywhVar.zzd |= 8;
        ywhVar.zzh = z;
    }

    public static /* synthetic */ void o(ywh ywhVar) {
        ywhVar.zzd |= 16;
        ywhVar.zzi = 0;
    }

    public static /* synthetic */ void p(ywh ywhVar, long j) {
        ywhVar.zzd |= 4;
        ywhVar.zzg = j;
    }

    public static /* synthetic */ void q(ywh ywhVar) {
        ywhVar.zzd |= 2;
        ywhVar.zzf = true;
    }

    public static qwh r() {
        return (qwh) zzb.f();
    }

    @Override // a8h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new qgh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ywh();
        }
        if (i2 == 4) {
            return new qwh(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
