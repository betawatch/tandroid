// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z80 implements f68 {
    public static final z80 a = new z80();
    public static final bj4 b = bj4.c("name");
    public static final bj4 c = bj4.c("importance");
    public static final bj4 d = bj4.c("frames");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        e43 e43Var = (e43) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, ((sb0) e43Var).a);
        sb0 sb0Var = (sb0) e43Var;
        g68Var.e(c, sb0Var.b);
        g68Var.a(d, sb0Var.c);
    }
}
