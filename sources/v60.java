// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class v60 implements gv7 {
    public static final v60 a = new v60();
    public static final qc4 b = qc4.c("timestamp");
    public static final qc4 c = qc4.c(TeXSymbolParser.TYPE_ATTR);
    public static final qc4 d = qc4.c("app");
    public static final qc4 e = qc4.c("device");
    public static final qc4 f = qc4.c("log");
    public static final qc4 g = qc4.c("rollouts");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        b13 b13Var = (b13) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.g(b, ((d90) b13Var).a);
        d90 d90Var = (d90) b13Var;
        hv7Var.a(c, d90Var.b);
        hv7Var.a(d, d90Var.c);
        hv7Var.a(e, d90Var.d);
        hv7Var.a(f, d90Var.e);
        hv7Var.a(g, d90Var.f);
    }
}
