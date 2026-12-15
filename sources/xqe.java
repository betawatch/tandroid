// default package

/* loaded from: classes.dex */
public final class xqe extends pyd {
    private static volatile t8e zzbg;
    private static final xqe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        xqe xqeVar = new xqe();
        zzbiv = xqeVar;
        pyd.c(xqe.class, xqeVar);
    }

    public static wqe j() {
        return (wqe) ((nyd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, t8e] */
    @Override // pyd
    public final Object a(int i) {
        t8e t8eVar;
        switch (ire.a[i - 1]) {
            case 1:
                return new xqe();
            case 2:
                return new wqe(zzbiv);
            case 3:
                return new y9e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                t8e t8eVar2 = zzbg;
                if (t8eVar2 != null) {
                    return t8eVar2;
                }
                synchronized (xqe.class) {
                    t8e t8eVar3 = zzbg;
                    t8eVar = t8eVar3;
                    if (t8eVar3 == null) {
                        ?? oydVar = new oyd();
                        zzbg = oydVar;
                        t8eVar = oydVar;
                    }
                }
                return t8eVar;
            case 6:
                return (byte) 1;
            default:
                zad.b();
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
