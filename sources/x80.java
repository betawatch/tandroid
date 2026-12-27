// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x80 implements f68 {
    public static final x80 a = new x80();
    public static final bj4 b = bj4.c(TeXSymbolParser.TYPE_ATTR);
    public static final bj4 c = bj4.c("reason");
    public static final bj4 d = bj4.c("frames");
    public static final bj4 e = bj4.c("causedBy");
    public static final bj4 f = bj4.c("overflowCount");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        b43 b43Var = (b43) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, ((qb0) b43Var).a);
        qb0 qb0Var = (qb0) b43Var;
        g68Var.a(c, qb0Var.b);
        g68Var.a(d, qb0Var.c);
        g68Var.a(e, qb0Var.d);
        g68Var.e(f, qb0Var.e);
    }
}
