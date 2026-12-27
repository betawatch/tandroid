// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class v80 implements t68 {
    public static final v80 a = new v80();
    public static final cj4 b = cj4.c("baseAddress");
    public static final cj4 c = cj4.c("size");
    public static final cj4 d = cj4.c("name");
    public static final cj4 e = cj4.c("uuid");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        b43 b43Var = (b43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.g(b, ((pb0) b43Var).a);
        pb0 pb0Var = (pb0) b43Var;
        u68Var.g(c, pb0Var.b);
        u68Var.a(d, pb0Var.c);
        String str = pb0Var.d;
        u68Var.a(e, str != null ? str.getBytes(s43.a) : null);
    }
}
