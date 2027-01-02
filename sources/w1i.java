// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w1i extends hfh {
    private static final w1i zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private nyh zzg;
    private zyh zzh;

    static {
        w1i w1iVar = new w1i();
        zzb = w1iVar;
        hfh.k(w1i.class, w1iVar);
    }

    public static /* synthetic */ void n(w1i w1iVar, huh huhVar) {
        w1iVar.zzf = huhVar;
        w1iVar.zze = 2;
    }

    public static /* synthetic */ void o(w1i w1iVar, hvh hvhVar) {
        w1iVar.zzf = hvhVar;
        w1iVar.zze = 3;
    }

    public static /* synthetic */ void p(w1i w1iVar, xwh xwhVar) {
        xwhVar.getClass();
        w1iVar.zzf = xwhVar;
        w1iVar.zze = 7;
    }

    public static /* synthetic */ void q(w1i w1iVar, nyh nyhVar) {
        nyhVar.getClass();
        w1iVar.zzg = nyhVar;
        w1iVar.zzd |= 1;
    }

    public static /* synthetic */ void r(w1i w1iVar, c3i c3iVar) {
        w1iVar.zzf = c3iVar;
        w1iVar.zze = 8;
    }

    public static /* synthetic */ void s(w1i w1iVar, q3i q3iVar) {
        w1iVar.zzf = q3iVar;
        w1iVar.zze = 4;
    }

    public static n1i t() {
        return (n1i) zzb.f();
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", huh.class, hvh.class, q3i.class, xxh.class, "zzh", xwh.class, c3i.class});
        }
        if (i2 == 3) {
            return new w1i();
        }
        if (i2 == 4) {
            return new n1i(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
