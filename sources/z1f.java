// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z1f implements j58 {
    public static final z1f a = new z1f();
    public static final fi4 b = new fi4("maxMs", y40.o(cyb.n(i8e.class, new d6e(1))));
    public static final fi4 c = new fi4("minMs", y40.o(cyb.n(i8e.class, new d6e(2))));
    public static final fi4 d = new fi4("avgMs", y40.o(cyb.n(i8e.class, new d6e(3))));
    public static final fi4 e = new fi4("firstQuartileMs", y40.o(cyb.n(i8e.class, new d6e(4))));
    public static final fi4 f = new fi4("medianMs", y40.o(cyb.n(i8e.class, new d6e(5))));
    public static final fi4 g = new fi4("thirdQuartileMs", y40.o(cyb.n(i8e.class, new d6e(6))));

    @Override // g94
    public final void a(Object obj, Object obj2) {
        dtf dtfVar = (dtf) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, dtfVar.a);
        k58Var.a(c, dtfVar.b);
        k58Var.a(d, dtfVar.c);
        k58Var.a(e, dtfVar.d);
        k58Var.a(f, dtfVar.e);
        k58Var.a(g, dtfVar.f);
    }
}
