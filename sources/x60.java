// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x60 implements wv7 {
    public static final x60 a = new x60();
    public static final kd4 b = kd4.c("arch");
    public static final kd4 c = kd4.c("model");
    public static final kd4 d = kd4.c("cores");
    public static final kd4 e = kd4.c("ram");
    public static final kd4 f = kd4.c("diskSpace");
    public static final kd4 g = kd4.c("simulator");
    public static final kd4 h = kd4.c("state");
    public static final kd4 i = kd4.c("manufacturer");
    public static final kd4 j = kd4.c("modelClass");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.e(b, ((o90) g13Var).a);
        o90 o90Var = (o90) g13Var;
        xv7Var.a(c, o90Var.b);
        xv7Var.e(d, o90Var.c);
        xv7Var.g(e, o90Var.d);
        xv7Var.g(f, o90Var.e);
        xv7Var.d(g, o90Var.f);
        xv7Var.e(h, o90Var.g);
        xv7Var.a(i, o90Var.h);
        xv7Var.a(j, o90Var.i);
    }
}
