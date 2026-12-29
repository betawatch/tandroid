// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v7h extends ith {
    private static final v7h zzi;
    private static volatile x1i zzj;
    private int zzc;
    private c7h zzd;
    private q7h zze;
    private m7h zzf;
    private int zzg;
    private boolean zzh;

    static {
        v7h v7hVar = new v7h();
        zzi = v7hVar;
        ith.g(v7h.class, v7hVar);
    }

    public static u7h k() {
        return (u7h) ((eth) zzi.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, x1i] */
    @Override // ith
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new v7h();
            case 2:
                return new u7h(zzi);
            case 3:
                return new n2i(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                x1i x1iVar2 = zzj;
                if (x1iVar2 != null) {
                    return x1iVar2;
                }
                synchronized (v7h.class) {
                    x1i x1iVar3 = zzj;
                    x1iVar = x1iVar3;
                    if (x1iVar3 == null) {
                        ?? dthVar = new dth();
                        zzj = dthVar;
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

    public final void j(m7h m7hVar) {
        this.zzf = m7hVar;
        this.zzc |= 4;
    }
}
