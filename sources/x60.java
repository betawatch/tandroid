// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class x60 implements m08 {
    public static final x60 a = new x60();
    public static final pe4 b = pe4.c("requestTimeMs");
    public static final pe4 c = pe4.c("requestUptimeMs");
    public static final pe4 d = pe4.c("clientInfo");
    public static final pe4 e = pe4.c("logSource");
    public static final pe4 f = pe4.c("logSourceName");
    public static final pe4 g = pe4.c("logEvent");
    public static final pe4 h = pe4.c("qosTier");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        ml6 ml6Var = (ml6) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ((mb0) ml6Var).a);
        mb0 mb0Var = (mb0) ml6Var;
        n08Var.g(c, mb0Var.b);
        n08Var.a(d, mb0Var.c);
        n08Var.a(e, mb0Var.d);
        n08Var.a(f, mb0Var.e);
        n08Var.a(g, mb0Var.f);
        n08Var.a(h, q99.a);
    }
}
