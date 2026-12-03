// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class y60 implements wv7 {
    public static final y60 a = new y60();
    public static final kd4 b = kd4.c("generator");
    public static final kd4 c = kd4.c("identifier");
    public static final kd4 d = kd4.c("appQualitySessionId");
    public static final kd4 e = kd4.c("startedAt");
    public static final kd4 f = kd4.c("endedAt");
    public static final kd4 g = kd4.c("crashed");
    public static final kd4 h = kd4.c("app");
    public static final kd4 i = kd4.c("user");
    public static final kd4 j = kd4.c("os");
    public static final kd4 k = kd4.c("device");
    public static final kd4 l = kd4.c("events");
    public static final kd4 m = kd4.c("generatorType");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        x13 x13Var = (x13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((k90) x13Var).a);
        k90 k90Var = (k90) x13Var;
        xv7Var.a(c, k90Var.b.getBytes(y13.a));
        xv7Var.a(d, k90Var.c);
        xv7Var.g(e, k90Var.d);
        xv7Var.a(f, k90Var.e);
        xv7Var.d(g, k90Var.f);
        xv7Var.a(h, k90Var.g);
        xv7Var.a(i, k90Var.h);
        xv7Var.a(j, k90Var.i);
        xv7Var.a(k, k90Var.j);
        xv7Var.a(l, k90Var.k);
        xv7Var.e(m, k90Var.l);
    }
}
