// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class yee implements hv7 {
    public static final yee a = new yee();
    public static final pc4 b = new pc4("maxMs", m00.n(psb.r(vud.class, new ntd(1))));
    public static final pc4 c = new pc4("minMs", m00.n(psb.r(vud.class, new ntd(2))));
    public static final pc4 d = new pc4("avgMs", m00.n(psb.r(vud.class, new ntd(3))));
    public static final pc4 e = new pc4("firstQuartileMs", m00.n(psb.r(vud.class, new ntd(4))));
    public static final pc4 f = new pc4("medianMs", m00.n(psb.r(vud.class, new ntd(5))));
    public static final pc4 g = new pc4("thirdQuartileMs", m00.n(psb.r(vud.class, new ntd(6))));

    @Override // t44
    public final void a(Object obj, Object obj2) {
        d0f d0fVar = (d0f) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, d0fVar.a);
        iv7Var.a(c, d0fVar.b);
        iv7Var.a(d, d0fVar.c);
        iv7Var.a(e, d0fVar.d);
        iv7Var.a(f, d0fVar.e);
        iv7Var.a(g, d0fVar.f);
    }
}
