// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class v70 implements gv7 {
    public static final v70 a = new v70();
    public static final qc4 b = new qc4("currentCacheSizeBytes", m00.n(m00.m(f19.class, new ux(1))));
    public static final qc4 c = new qc4("maxCacheSizeBytes", m00.n(m00.m(f19.class, new ux(2))));

    @Override // u44
    public final void a(Object obj, Object obj2) {
        dab dabVar = (dab) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.g(b, dabVar.a);
        hv7Var.g(c, dabVar.b);
    }
}
