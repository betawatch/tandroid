// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x60 implements fz7 {
    public static final x60 a = new x60();
    public static final re4 b = re4.c("requestTimeMs");
    public static final re4 c = re4.c("requestUptimeMs");
    public static final re4 d = re4.c("clientInfo");
    public static final re4 e = re4.c("logSource");
    public static final re4 f = re4.c("logSourceName");
    public static final re4 g = re4.c("logEvent");
    public static final re4 h = re4.c("qosTier");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        xk6 xk6Var = (xk6) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, ((mb0) xk6Var).a);
        mb0 mb0Var = (mb0) xk6Var;
        gz7Var.g(c, mb0Var.b);
        gz7Var.a(d, mb0Var.c);
        gz7Var.a(e, mb0Var.d);
        gz7Var.a(f, mb0Var.e);
        gz7Var.a(g, mb0Var.f);
        gz7Var.a(h, s79.a);
    }
}
