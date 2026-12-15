// default package

/* loaded from: classes.dex */
public final class vqe extends nyd {
    private static volatile r8e zzbg;
    private static final vqe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        vqe vqeVar = new vqe();
        zzbiv = vqeVar;
        nyd.c(vqe.class, vqeVar);
    }

    public static uqe j() {
        return (uqe) ((lyd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r8e] */
    @Override // nyd
    public final Object a(int i) {
        r8e r8eVar;
        switch (gre.a[i - 1]) {
            case 1:
                return new vqe();
            case 2:
                return new uqe(zzbiv);
            case 3:
                return new w9e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                r8e r8eVar2 = zzbg;
                if (r8eVar2 != null) {
                    return r8eVar2;
                }
                synchronized (vqe.class) {
                    r8e r8eVar3 = zzbg;
                    r8eVar = r8eVar3;
                    if (r8eVar3 == null) {
                        ?? mydVar = new myd();
                        zzbg = mydVar;
                        r8eVar = mydVar;
                    }
                }
                return r8eVar;
            case 6:
                return (byte) 1;
            default:
                xad.b();
            case 7:
                return null;
        }
    }

    public final int e() {
        return this.zzya;
    }

    public final boolean f() {
        return (this.zzbb & 1) == 1;
    }

    public final String g() {
        return this.zzbis;
    }

    public final long h() {
        return this.zzbit;
    }

    public final long i() {
        return this.zzbiu;
    }

    public final void k(String str) {
        this.zzbb |= 2;
        this.zzbis = str;
    }

    public final void l(long j) {
        this.zzbb |= 4;
        this.zzbit = j;
    }

    public final void m(long j) {
        this.zzbb |= 8;
        this.zzbiu = j;
    }
}
