// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class z60 implements m08 {
    public static final z60 a = new z60();
    public static final pe4 b = pe4.c("arch");
    public static final pe4 c = pe4.c("libraryName");
    public static final pe4 d = pe4.c("buildId");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        p13 p13Var = (p13) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((p90) p13Var).a);
        p90 p90Var = (p90) p13Var;
        n08Var.a(c, p90Var.b);
        n08Var.a(d, p90Var.c);
    }
}
