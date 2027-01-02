// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xwh extends hfh {
    private static final xwh zzb;

    static {
        xwh xwhVar = new xwh();
        zzb = xwhVar;
        hfh.k(xwh.class, xwhVar);
    }

    public static xwh n() {
        return zzb;
    }

    @Override // hfh
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new xnh(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new xwh();
        }
        if (i2 == 4) {
            return new j2h(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
