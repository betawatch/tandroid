// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x80 implements t68 {
    public static final x80 a = new x80();
    public static final cj4 b = cj4.c(TeXSymbolParser.TYPE_ATTR);
    public static final cj4 c = cj4.c("reason");
    public static final cj4 d = cj4.c("frames");
    public static final cj4 e = cj4.c("causedBy");
    public static final cj4 f = cj4.c("overflowCount");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        c43 c43Var = (c43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, ((qb0) c43Var).a);
        qb0 qb0Var = (qb0) c43Var;
        u68Var.a(c, qb0Var.b);
        u68Var.a(d, qb0Var.c);
        u68Var.a(e, qb0Var.d);
        u68Var.e(f, qb0Var.e);
    }
}
