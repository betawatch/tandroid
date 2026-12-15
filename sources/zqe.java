// default package

/* loaded from: classes.dex */
public final class zqe extends ryd {
    private static volatile v8e zzbg;
    private static final zqe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        zqe zqeVar = new zqe();
        zzbiv = zqeVar;
        ryd.c(zqe.class, zqeVar);
    }

    public static yqe j() {
        return (yqe) ((pyd) zzbiv.a(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, v8e] */
    @Override // ryd
    public final Object a(int i) {
        v8e v8eVar;
        switch (kre.a[i - 1]) {
            case 1:
                return new zqe();
            case 2:
                return new yqe(zzbiv);
            case 3:
                return new aae(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                v8e v8eVar2 = zzbg;
                if (v8eVar2 != null) {
                    return v8eVar2;
                }
                synchronized (zqe.class) {
                    v8e v8eVar3 = zzbg;
                    v8eVar = v8eVar3;
                    if (v8eVar3 == null) {
                        ?? qydVar = new qyd();
                        zzbg = qydVar;
                        v8eVar = qydVar;
                    }
                }
                return v8eVar;
            case 6:
                return (byte) 1;
            default:
                bbd.b();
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
