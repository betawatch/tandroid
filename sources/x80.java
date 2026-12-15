// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x80 implements gz7 {
    public static final x80 a = new x80();
    public static final se4 b = se4.c("rolloutId");
    public static final se4 c = se4.c("parameterKey");
    public static final se4 d = se4.c("parameterValue");
    public static final se4 e = se4.c("variantId");
    public static final se4 f = se4.c("templateVersion");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        yv9 yv9Var = (yv9) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((tb0) yv9Var).b);
        tb0 tb0Var = (tb0) yv9Var;
        hz7Var.a(c, tb0Var.c);
        hz7Var.a(d, tb0Var.d);
        hz7Var.a(e, tb0Var.e);
        hz7Var.g(f, tb0Var.f);
    }
}
