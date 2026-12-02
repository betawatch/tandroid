// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class v70 implements hv7 {
    public static final v70 a = new v70();
    public static final pc4 b = new pc4("currentCacheSizeBytes", m00.n(m00.m(g19.class, new ux(1))));
    public static final pc4 c = new pc4("maxCacheSizeBytes", m00.n(m00.m(g19.class, new ux(2))));

    @Override // t44
    public final void a(Object obj, Object obj2) {
        eab eabVar = (eab) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.g(b, eabVar.a);
        iv7Var.g(c, eabVar.b);
    }
}
