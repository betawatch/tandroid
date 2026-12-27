// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zyg extends jcg {
    private static final zyg zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private qvg zzg;
    private cwg zzh;

    static {
        zyg zygVar = new zyg();
        zzb = zygVar;
        jcg.k(zyg.class, zygVar);
    }

    public static /* synthetic */ void n(zyg zygVar, krg krgVar) {
        zygVar.zzf = krgVar;
        zygVar.zze = 2;
    }

    public static /* synthetic */ void o(zyg zygVar, ksg ksgVar) {
        zygVar.zzf = ksgVar;
        zygVar.zze = 3;
    }

    public static /* synthetic */ void p(zyg zygVar, aug augVar) {
        augVar.getClass();
        zygVar.zzf = augVar;
        zygVar.zze = 7;
    }

    public static /* synthetic */ void q(zyg zygVar, qvg qvgVar) {
        qvgVar.getClass();
        zygVar.zzg = qvgVar;
        zygVar.zzd |= 1;
    }

    public static /* synthetic */ void r(zyg zygVar, e0h e0hVar) {
        zygVar.zzf = e0hVar;
        zygVar.zze = 8;
    }

    public static /* synthetic */ void s(zyg zygVar, t0h t0hVar) {
        zygVar.zzf = t0hVar;
        zygVar.zze = 4;
    }

    public static qyg t() {
        return (qyg) zzb.f();
    }

    @Override // jcg
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new alg(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", krg.class, ksg.class, t0h.class, avg.class, "zzh", aug.class, e0h.class});
        }
        if (i2 == 3) {
            return new zyg();
        }
        if (i2 == 4) {
            return new qyg(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
