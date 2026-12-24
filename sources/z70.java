// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class z70 implements m08 {
    public static final z70 a = new z70();
    public static final pe4 b = pe4.c("platform");
    public static final pe4 c = pe4.c("version");
    public static final pe4 d = pe4.c("buildVersion");
    public static final pe4 e = pe4.c("jailbroken");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        n23 n23Var = (n23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.e(b, ((va0) n23Var).a);
        va0 va0Var = (va0) n23Var;
        n08Var.a(c, va0Var.b);
        n08Var.a(d, va0Var.c);
        n08Var.d(e, va0Var.d);
    }
}
