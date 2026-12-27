// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v80 implements f68 {
    public static final v80 a = new v80();
    public static final bj4 b = bj4.c("baseAddress");
    public static final bj4 c = bj4.c("size");
    public static final bj4 d = bj4.c("name");
    public static final bj4 e = bj4.c("uuid");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        a43 a43Var = (a43) obj;
        g68 g68Var = (g68) obj2;
        g68Var.g(b, ((pb0) a43Var).a);
        pb0 pb0Var = (pb0) a43Var;
        g68Var.g(c, pb0Var.b);
        g68Var.a(d, pb0Var.c);
        String str = pb0Var.d;
        g68Var.a(e, str != null ? str.getBytes(r43.a) : null);
    }
}
