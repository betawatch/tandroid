// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w6h extends ith {
    private static final w6h zzf;
    private static volatile x1i zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        w6h w6hVar = new w6h();
        zzf = w6hVar;
        ith.g(w6h.class, w6hVar);
    }

    public static v6h k() {
        return (v6h) ((eth) zzf.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new w6h();
            case 2:
                return new v6h(zzf);
            case 3:
                return new n2i(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x1i x1iVar2 = zzg;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (w6h.class) {
                    x1i x1iVar3 = zzg;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zzg = dthVar;
                        x1iVar = dthVar;
                    }
                }
                return x1iVar;
            case 6:
                return (byte) 1;
            default:
                i3g.b();
            case 7:
                return null;
        }
    }

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
