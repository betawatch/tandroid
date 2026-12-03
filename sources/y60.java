// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class y60 implements xv7 {
    public static final y60 a = new y60();
    public static final ld4 b = ld4.c("arch");
    public static final ld4 c = ld4.c("model");
    public static final ld4 d = ld4.c("cores");
    public static final ld4 e = ld4.c("ram");
    public static final ld4 f = ld4.c("diskSpace");
    public static final ld4 g = ld4.c("simulator");
    public static final ld4 h = ld4.c("state");
    public static final ld4 i = ld4.c("manufacturer");
    public static final ld4 j = ld4.c("modelClass");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        h13 h13Var = (h13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.e(b, ((p90) h13Var).a);
        p90 p90Var = (p90) h13Var;
        yv7Var.a(c, p90Var.b);
        yv7Var.e(d, p90Var.c);
        yv7Var.g(e, p90Var.d);
        yv7Var.g(f, p90Var.e);
        yv7Var.d(g, p90Var.f);
        yv7Var.e(h, p90Var.g);
        yv7Var.a(i, p90Var.h);
        yv7Var.a(j, p90Var.i);
    }
}
