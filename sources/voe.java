// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class voe implements m08 {
    public static final voe a = new voe();
    public static final pe4 b = new pe4("imageFormat", o40.o(m0c.q(q3e.class, new i2e(1))));
    public static final pe4 c = new pe4("originalImageSize", o40.o(m0c.q(q3e.class, new i2e(2))));
    public static final pe4 d = new pe4("compressedImageSize", o40.o(m0c.q(q3e.class, new i2e(3))));
    public static final pe4 e = new pe4("isOdmlImage", o40.o(m0c.q(q3e.class, new i2e(4))));

    @Override // k64
    public final void a(Object obj, Object obj2) {
        v9f v9fVar = (v9f) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, v9fVar.a);
        n08Var.a(c, v9fVar.b);
        n08Var.a(d, null);
        n08Var.a(e, null);
    }
}
