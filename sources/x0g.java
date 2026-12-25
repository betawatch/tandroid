// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x0g extends y5g {
    private static final x0g zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        x0g x0gVar = new x0g();
        zzb = x0gVar;
        y5g.e(x0g.class, x0gVar);
    }

    @Override // y5g
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            jxe jxeVar = jxe.s;
            return new v7g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzd", "zze", jxeVar, "zzf", jxeVar});
        }
        if (i2 == 3) {
            return new x0g();
        }
        if (i2 == 4) {
            return new zzf(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
