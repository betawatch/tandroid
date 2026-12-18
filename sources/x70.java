// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x70 implements j58 {
    public static final x70 a = new x70();
    public static final fi4 b = fi4.c("baseAddress");
    public static final fi4 c = fi4.c("size");
    public static final fi4 d = fi4.c("name");
    public static final fi4 e = fi4.c("uuid");

    @Override // g94
    public final void a(Object obj, Object obj2) {
        g33 g33Var = (g33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, ((ra0) g33Var).a);
        ra0 ra0Var = (ra0) g33Var;
        k58Var.g(c, ra0Var.b);
        k58Var.a(d, ra0Var.c);
        String str = ra0Var.d;
        k58Var.a(e, str != null ? str.getBytes(x33.a) : null);
    }
}
