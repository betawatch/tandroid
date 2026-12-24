// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class z80 implements y68 {
    public static final z80 a = new z80();
    public static final jj4 b = jj4.c(TeXSymbolParser.TYPE_ATTR);
    public static final jj4 c = jj4.c("reason");
    public static final jj4 d = jj4.c("frames");
    public static final jj4 e = jj4.c("causedBy");
    public static final jj4 f = jj4.c("overflowCount");

    @Override // na4
    public final void a(Object obj, Object obj2) {
        k43 k43Var = (k43) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, ((sb0) k43Var).a);
        sb0 sb0Var = (sb0) k43Var;
        z68Var.a(c, sb0Var.b);
        z68Var.a(d, sb0Var.c);
        z68Var.a(e, sb0Var.d);
        z68Var.e(f, sb0Var.e);
    }
}
