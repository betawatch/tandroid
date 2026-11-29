// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zje implements et7 {
    public static final zje a = new zje();
    public static final vb4 b = new vb4("maxMs", b10.n(yqb.p(gqd.class, new bod(1))));
    public static final vb4 c = new vb4("minMs", b10.n(yqb.p(gqd.class, new bod(2))));
    public static final vb4 d = new vb4("avgMs", b10.n(yqb.p(gqd.class, new bod(3))));
    public static final vb4 e = new vb4("firstQuartileMs", b10.n(yqb.p(gqd.class, new bod(4))));
    public static final vb4 f = new vb4("medianMs", b10.n(yqb.p(gqd.class, new bod(5))));
    public static final vb4 g = new vb4("thirdQuartileMs", b10.n(yqb.p(gqd.class, new bod(6))));

    @Override // q44
    public final void a(Object obj, Object obj2) {
        dbf dbfVar = (dbf) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, dbfVar.a);
        ft7Var.a(c, dbfVar.b);
        ft7Var.a(d, dbfVar.c);
        ft7Var.a(e, dbfVar.d);
        ft7Var.a(f, dbfVar.e);
        ft7Var.a(g, dbfVar.f);
    }
}
